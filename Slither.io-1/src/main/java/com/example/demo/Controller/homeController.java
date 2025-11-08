package com.example.demo.Controller;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import org.springframework.boot.ApplicationRunner;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.springframework.ui.Model;

import com.example.demo.Entity.Campaign;
import com.example.demo.Entity.Notify;
import com.example.demo.Entity.RequireNapTien;
import com.example.demo.Entity.User;
import com.example.demo.Entity.require_ruttien;
import com.example.demo.Enum.StatusCP;
import com.example.demo.Repository.CampaignRepository;
import com.example.demo.Repository.RequireNaptienRepository;
import com.example.demo.Repository.Require_ruttienRepository;
import com.example.demo.Repository.UserRepository;
import com.example.demo.Service.NotifyService;
import com.example.demo.Service.RegisterService;
import com.example.demo.vnpay.index;
import jakarta.servlet.http.HttpSession;

@Controller
public class homeController {

    private final ApplicationRunner clearJdbcSessions;

	private final RequireNaptienRepository naptienRepository;
	  private final CampaignRepository campaignRepository;
	  private final UserRepository userRepository;
	  private final NotifyService notifyService;
	private final Require_ruttienRepository require_ruttienRepository;
	private final RequireNaptienRepository requireNaptienRepository;

	  public homeController(RequireNaptienRepository requireNaptienRepository, Require_ruttienRepository require_ruttienRepository, RequireNaptienRepository naptienRepository, CampaignRepository campaignRepository, UserRepository userRepository,NotifyService notifyService, ApplicationRunner clearJdbcSessions) {
		  this.campaignRepository = campaignRepository;
		  this.userRepository = userRepository;
		  this.notifyService = notifyService;
		  this.naptienRepository = naptienRepository;
		  this.clearJdbcSessions = clearJdbcSessions;
		  this.require_ruttienRepository = require_ruttienRepository;
		  this.requireNaptienRepository = requireNaptienRepository;
	  }
	
@GetMapping("/home")
public String home() {
	return "clien/home";
}
@GetMapping("/job")
public String Job(Model model) {
	List<Campaign> campaign = campaignRepository.findAll();
	model.addAttribute("campaign", campaign);
	return "clien/job";
	
}
@GetMapping("/detail_job/{id}")
public String detail(@PathVariable("id")Long id, Model model ) {
	Campaign campaign = campaignRepository.findById(id).orElseThrow();
	model.addAttribute("campaign", campaign);
	return "clien/detail_job";
}
@GetMapping("/home1")
public String home1(Model model , @AuthenticationPrincipal org.springframework.security.core.userdetails.User principal , HttpSession session) {
    User u = userRepository.findByEmail(principal.getUsername())
    		.orElseThrow(() -> new UsernameNotFoundException("Không tìm thấy user"));
    session.setAttribute("user", u.getId());
    List<Campaign> list = campaignRepository.findByStatus(StatusCP.approved);
    session.getAttribute("user");
    System.out.println(">>> Campaigns size = " + list.size());
    if (!list.isEmpty()) {
        String a = list.get(0).getBrief();
        int s = a.indexOf(".");
        String result = (s != -1) ? a.substring(0, s+1) : a;
        model.addAttribute("firstBrief", result);
    }
    List<Notify>thongbao= notifyService.Thongbao(u);
    System.out.println(thongbao.size());
   session.setAttribute("notify", thongbao.size());
   model.addAttribute("thongbao", thongbao);
    model.addAttribute("campaigns", list);
	List<Campaign> campaign = campaignRepository.findAll();
	model.addAttribute("campaign", campaign);
    return "Kol/home1";
}
@GetMapping("/return")
public String Pay(HttpSession session,
                  RedirectAttributes redirectAttributes,
                  @RequestParam Map<String, String> params,Model model) throws Exception {

  try {
	  String responseCode = params.get("vnp_ResponseCode");
        String txnRef = params.get("vnp_TxnRef");

        if (txnRef == null || !"00".equals(responseCode)) {
            redirectAttributes.addFlashAttribute("errorMessage", "Thanh toán thất bại hoặc bị hủy!");
            return "redirect:/manage_campaign";
        }
        BigDecimal total = (BigDecimal) session.getAttribute("total");
   if( session.getAttribute("user")!=null){
	   Long id =(Long)session.getAttribute("user");
	    User user = userRepository.findById(id).orElseThrow();
	    BigDecimal vi = user.getVi();
	    vi = vi.add(total);
	    user.setVi(vi);
	    userRepository.save(user);
	    
	    RequireNapTien napTien = new RequireNapTien();
	    napTien.setAmount(total);
	    napTien.setBankAccountName("NGUYEN VAN A");
	    napTien.setBankAccountNumber("9704198526191432198");
	    napTien.setBankName((String)session.getAttribute("tenNganHang"));
	    napTien.setUpdatedAt(LocalDateTime.now());
	    napTien.setUserId(id);
	    naptienRepository.save(napTien);
	    List<RequireNapTien> naptien = naptienRepository.findAllByUserId(id);
	    model.addAttribute("naptien", naptien);

   }
   else {
	   Long id =(Long)session.getAttribute("brand_id");
	    User user = userRepository.findById(id).orElseThrow();	
	    BigDecimal vi = user.getVi();
	    vi = vi.add(total);
	    user.setVi(vi);
	    userRepository.save(user);
	    
	    RequireNapTien napTien = new RequireNapTien();
	    napTien.setAmount(total);
	    napTien.setBankAccountName("NGUYEN VAN A");
	    napTien.setBankAccountNumber("9704198526191432198");
	    napTien.setBankName((String)session.getAttribute("tenNganHang"));
	    napTien.setUpdatedAt(LocalDateTime.now());
	    napTien.setUserId(id);
	    naptienRepository.save(napTien);
	    List<RequireNapTien> naptien = naptienRepository.findAllByUserId(id);
	    model.addAttribute("naptien", naptien);

	}
   session.setAttribute("vnpay", "vnpay");
   return "clien/history_naptien";


} catch (IllegalArgumentException | NoSuchElementException e) {
    // Bắt lỗi logic sai (như ID sai, dữ liệu không hợp lệ) → quay lại trang checkout với thông báo lỗi
    redirectAttributes.addFlashAttribute("errorMessage", "Đặt hàng thất bại: " + e.getMessage());
    return "redirect:/brand/manage_campaign";

} catch (RuntimeException e) {
    // Lỗi hệ thống (ví dụ: lỗi database) → ghi log và thông báo lỗi
    e.printStackTrace(); // In lỗi ra console để debug
    redirectAttributes.addFlashAttribute("errorMessage", "Đặt hàng thất bại do lỗi hệ thống: " + e.getMessage());
    return "redirect:/manage_campaign";
}
  


}
@PostMapping("/thanhtoan")
public String thanhtoan(@RequestParam String tenNganHang,
                        @RequestParam BigDecimal soTien,
                        HttpSession session) {
    // Lưu dạng String cũng được, nhưng không bắt buộc; bạn có thể lưu Long luôn
    session.setAttribute("total", soTien);
    session.setAttribute("tenNganHang", tenNganHang);
    return "redirect:/vnpay/pay";
}
@GetMapping("/history_withdraw")
public String history_withdraw( Model model,   HttpSession session) {
	if (session.getAttribute("brand_id")!=null) {
		Long id = (Long)session.getAttribute("brand_id");
		List<require_ruttien> ruttien= require_ruttienRepository.findAllByUserId(id);
		model.addAttribute("ruttien", ruttien);

	}
	else {
		Long id = (Long)session.getAttribute("user");
		List<require_ruttien> ruttien= require_ruttienRepository.findAllByUserId(id);
		model.addAttribute("ruttien", ruttien);
	}

	return "clien/Withdrawal_history";	}

@PostMapping("/rutTien")
public String rutTien(
        @RequestParam("soTaiKhoan") String soTaiKhoan,
        @RequestParam("chuTaiKhoan") String chuTaiKhoan,
        @RequestParam("tenNganHang") String tenNganHang,
        @RequestParam("soTien") BigDecimal soTien,
        HttpSession session,
        Model model) {
	
	if (session.getAttribute("brand_id")!=null) {
		
		long id = (long)session.getAttribute("brand_id");
		User user_id = userRepository.findById(id).orElseThrow();
		BigDecimal vi = user_id.getVi();
		if (vi.compareTo(soTien) < 0) {
	        model.addAttribute("error", "❌ Số dư không đủ để rút!");
	        return "redirect:/kol/home";
		}
		require_ruttien r = new require_ruttien();
		r.setAmount(soTien);
		r.setBankAccountName(chuTaiKhoan);
		r.setBankName(tenNganHang);
		r.setStatus("pending");
		r.setUserId(id);
		r.setBank_number(soTaiKhoan);
	    r.setCreatedAt(LocalDateTime.now());
	    r.setUpdatedAt(LocalDateTime.now());
	require_ruttienRepository.save(r);
	User user = userRepository.findById(id).orElseThrow();
	BigDecimal currentBalance = user.getVi();
	BigDecimal newBalance = currentBalance.subtract(soTien);
	user.setVi(newBalance);
	userRepository.save(user);
	List<require_ruttien> ruttien= require_ruttienRepository.findAllByUserId(id);
	model.addAttribute("ruttien", ruttien);
	}
	else {
		long id = (long)session.getAttribute("user");
		require_ruttien r = new require_ruttien();
		r.setAmount(soTien);
		r.setBankAccountName(chuTaiKhoan);
		r.setBankName(tenNganHang);
		r.setStatus("pending");
		r.setUserId(id);
		r.setBank_number(soTaiKhoan);
	    r.setCreatedAt(LocalDateTime.now());
	    r.setUpdatedAt(LocalDateTime.now());
	require_ruttienRepository.save(r);
	User user = userRepository.findById(id).orElseThrow();
	BigDecimal currentBalance = user.getVi();
	BigDecimal newBalance = currentBalance.subtract(soTien);
	user.setVi(newBalance);
	userRepository.save(user);
	List<require_ruttien> ruttien= require_ruttienRepository.findAllByUserId(id);
	model.addAttribute("ruttien", ruttien);
	}
	
	return "clien/Withdrawal_history";
			
}
@GetMapping("/ruttien")
public String ruttien() {
	return "clien/ruttien";
}


@GetMapping("/naptien")
public String naptien() {
	return "clien/naptien";
}
@GetMapping("/history_naptien")
public String history_Naptien( Model model,   HttpSession session) {
	if (session.getAttribute("brand_id")!=null) {
		Long id = (Long)session.getAttribute("brand_id");
		List<RequireNapTien> naptien= requireNaptienRepository.findAllByUserId(id);
		model.addAttribute("naptien", naptien);
	}
	else {
		Long id = (Long)session.getAttribute("user");
		List<RequireNapTien> naptien= requireNaptienRepository.findAllByUserId(id);
		model.addAttribute("naptien", naptien);
	}

	return "clien/history_naptien";	}

}

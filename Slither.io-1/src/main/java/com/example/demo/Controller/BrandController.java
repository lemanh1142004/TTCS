package com.example.demo.Controller;
import java.io.IOException;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

import org.apache.tomcat.util.net.openssl.ciphers.Authentication;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.mail.MailSender;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.security.core.AuthenticatedPrincipal;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.w3c.dom.html.HTMLBodyElement;

import com.example.demo.DTO.CampaignDTO;
import com.example.demo.DTO.EmailFormDTO;
import com.example.demo.DTO.PaymentDTO;
import com.example.demo.Entity.Application;
import com.example.demo.Entity.Campaign;
import com.example.demo.Entity.Contract;
import com.example.demo.Entity.CreatorAccount;
import com.example.demo.Entity.Notify;
import com.example.demo.Entity.Payment;
import com.example.demo.Entity.Profile;
import com.example.demo.Entity.User;
import com.example.demo.Entity.kol_profile;
import com.example.demo.Entity.require_ruttien;
import com.example.demo.Enum.StatusApply;
import com.example.demo.Enum.StatusCP;
import com.example.demo.Repository.ApplicationRepository;
import com.example.demo.Repository.CampaignRepository;
import com.example.demo.Repository.ContractRepository;
import com.example.demo.Repository.UserRepository;
import com.example.demo.Repository.Creator_accountsRepository;
import com.example.demo.Repository.Kol_profileRepository;
import com.example.demo.Repository.NotifyRepository;
import com.example.demo.Repository.Require_ruttienRepository;
import com.example.demo.Service.UserService;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import jakarta.servlet.http.HttpSession;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import jakarta.websocket.server.PathParam;


@RequestMapping("/brand")


@Controller
public class BrandController {




    private final SecurityFilterChain filterChain;

    private final PasswordEncoder passwordEncoder;

	
	
	private final UserService userService;
	private final ApplicationRepository applicationRepository;
	private final UserRepository userRepository;
	private final CampaignRepository campaignRepository;
	private final Creator_accountsRepository creator_accountsRepository;
	private final NotifyRepository notifyRepository;
	private final Kol_profileRepository kol_profileRepository;
	private final JavaMailSender javaMailSender;
	private final ContractRepository contractRepository;

	
	@Autowired
	public BrandController(Require_ruttienRepository require_ruttienRepository
			, ContractRepository contractRepository
			, JavaMailSender javaMailSender
			, Kol_profileRepository kol_profileRepository
			, NotifyRepository notifyRepository
			, UserService userService
			,CampaignRepository campaignRepository
			,Creator_accountsRepository creator_accountsRepository 
			, ApplicationRepository applicationRepository
			, UserRepository userRepository
			, PasswordEncoder passwordEncoder
			, SecurityFilterChain filterChain) {
		this.userService = userService;
		this.applicationRepository = applicationRepository;
		this.userRepository = userRepository;
		this.campaignRepository = campaignRepository;
		this.creator_accountsRepository =creator_accountsRepository;
		this.notifyRepository = notifyRepository;
		this.kol_profileRepository = kol_profileRepository;
		this.javaMailSender = javaMailSender;
		this.passwordEncoder = passwordEncoder;
		this.filterChain = filterChain;
		this.contractRepository = contractRepository;
	}
	
		
	@GetMapping("/sendTo")
	public String SendTo(Model model,HttpSession session) {
		Long id = (Long)session.getAttribute("brand_id");
	    List<Campaign> campaigns = campaignRepository.findByBrandUserId(id);
	    
	    System.out.println(campaigns.size());
		model.addAttribute("EmailFormDTO", new EmailFormDTO());
	    model.addAttribute("campaigns", campaigns);
		
		return "brand/SendContract";
	}
	
	@GetMapping("/delete/{id}")
	public String delete(@PathVariable Long id, RedirectAttributes redirectAttributes) {
	    campaignRepository.deleteById(id);
	    redirectAttributes.addFlashAttribute("message", "Đã xóa thành công!");
	    return "redirect:/campaigns"; // quay lại trang danh sách
	}
	
	
	
	@PostMapping("/send")
	@Transactional
	public String SendEmail(@Valid @ModelAttribute("EmailFormDTO") EmailFormDTO form , RedirectAttributes ra, HttpSession session) throws IOException {
		  boolean isPdf = ((form.getFile() != null
				  && form.getFile().getOriginalFilename().toLowerCase().endsWith(".pdf")));
		  if (!isPdf) throw new IllegalArgumentException("Chỉ chấp nhận file PDF.");
		  String filename = "file hợp đồng";
		  Campaign campaign = campaignRepository.findById(form.getCampaign_id()).orElseThrow();
		  
			Long id = (Long)session.getAttribute("brand_id");
			User user = userRepository.findByEmail(form.getTo()).orElseThrow();
				
			Contract c = new Contract();
			c.setFile1(form.getFile().getBytes());
			c.setBrandUserId(id);
			c.setKolUserId(user.getId());
			c.setStatusContract("Pending");
			c.setCampaign_name(campaign.getName());
			c.setCampaign_id(form.getCampaign_id());
			c.setTotal(campaign.getBudgetCents());
			
			
		
			contractRepository.save(c);
			ra.addFlashAttribute("message", "Đã gửi thành công");
		  
		  
		  //tạo ra 1 mime dạng email hỗ trợ html , file đính kèm ,header....
		  MimeMessage mess = javaMailSender.createMimeMessage();
		  MimeMessageHelper helper;
		try {
				helper = new MimeMessageHelper(mess, true, "UTF-8");
				  //Người gửi 
			helper.setFrom("bui452893@gmail.com");
			//người nhận 
			  helper.setTo(form.getTo());
			  helper.setSubject(form.getSubject());
			  helper.setText(form.getHtmlBody(), true);
			  helper.addAttachment(
					   filename,
					   new ByteArrayResource(form.getFile().getBytes()),
					   "application/pdf"
					);	
			  javaMailSender.send(mess);	
			
		} catch (MessagingException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
	
		  return "brand/home";	
		  
	}
	@PostMapping("/contractSuccess")
	public String ContractSuccess(@RequestParam("file")MultipartFile file ,HttpSession session , RedirectAttributes ra ) throws IOException {
		
		return "redirect:/brand/home";
	}


	@GetMapping("/home")
	 public String home(Model model , @AuthenticationPrincipal org.springframework.security.core.userdetails.User principal , HttpSession session) {
	User u = userRepository.findByEmail(principal.getUsername()).orElseThrow(() -> new UsernameNotFoundException("Không tìm thấy user"));
	session.setAttribute("brand_id", u.getId());
	Long id = (Long)session.getAttribute("brand_id");
	System.out.println(id);
	session.setAttribute("brand", u.getProfile().getDisplayName()
			);
	User brand = userRepository.findById(u.getId()).orElseThrow();
	List<Campaign> list = campaignRepository.findByBrandUserId(id);
	List<Application> applications = new ArrayList<>();
	List<Contract> contract = contractRepository.findAll();
	for (Campaign c : list) {
	    System.out.println("Campaign ID = " + c.getId());
        List<Application> apps = applicationRepository.findByCampaignId(c.getId());
        applications.addAll(apps);
	}
	List<User> user = new ArrayList<>();
	List<CreatorAccount> creator = new ArrayList<>();
	
	for (Application a : applications) {
	  User u1 = userRepository.findById(a.getKol().getId()).orElseThrow(() -> new UsernameNotFoundException("not found " + a.getKol().getId()));
	  creator.addAll(creator_accountsRepository.findByCreatorUser(u1)); 
	  
	  user.add(u1); 	
	}
	session.setAttribute("vi", brand.getVi());
	model.addAttribute("user", brand);
	model.addAttribute("contract", contract);
	model.addAttribute("creator", creator);
	model.addAttribute("kol", user);
	model.addAttribute("applications", applications);
	
		return "brand/home";
	}
	@GetMapping("/viewCampaign/{id}")
	public String viewcampaign(Model model , @PathVariable Long id,HttpSession session) {
		System.out.println(id);
		Long id_user =(Long) session.getAttribute("brand_id");
		User user = userRepository.findById(id_user).orElseThrow();
		List<Campaign> campaign = campaignRepository.findTop5ByOrderByIdDesc();
		Campaign list= campaignRepository.findById(id).orElseThrow(()->new org.springframework.web.server.ResponseStatusException(
                org.springframework.http.HttpStatus.NOT_FOUND, "Campaign not found"));
		model.addAttribute("campaign", list);
		model.addAttribute("user", user);
		model.addAttribute("list_campaign", campaign);
		
		return "brand/ReviewCampaign";
	}
	
	@GetMapping("/Contract")
	public String Contract(Model model) {
		List<Contract> contract = contractRepository.findAll();

		model.addAttribute("contract", contract);
		return "brand/contract";

	}
	@GetMapping("/create")
	public String Create() {
		return "brand/campaign";
	}

	@GetMapping("/campaign")
		public String campaign(HttpSession session,Model model) {
		Long id = (Long)session.getAttribute("brand_id");
		User user = userRepository.findById(id).orElseThrow();
		session.setAttribute("user", user.getProfile().getDisplayName());
		List<Campaign> c = new ArrayList<>();
		List<Campaign> campaign = new ArrayList<>();
		campaign.addAll(campaignRepository.findByBrandUserId(id));
		model.addAttribute("campaign", campaign);
			return "brand/campaign_dashboard";
		}
	@GetMapping("/contract/file/{id}")
	public ResponseEntity<byte[]> getFile(@PathVariable Long id) {
		Contract c = contractRepository.findById(id).orElseThrow();

		return ResponseEntity.ok()
				//thông báo cho trình duyệt rằng đây là file hiển thị trên trang web , nếu đổi thành attchment thì sẽ tự động tải về máy
				.header(org.springframework.http.HttpHeaders.CONTENT_DISPOSITION, "inline")
				//nói với trình duyệt rằng đây là file pdf , body là file đó 
				.contentType(MediaType.APPLICATION_PDF).body(c.getFile1());
	}
	
	@GetMapping("/profile/{id}")
	public String profile(@PathVariable long id, HttpSession session, Model model) throws Exception {
		System.out.println(id);
		
		User user = userRepository.findById(id).orElseThrow(()-> new Exception("không tìm thấy brand_id"));
		System.out.println(user.getProfile().getDisplayName());
		model.addAttribute("user", user);
		return "brand/profile";
	}
	
	
	@GetMapping("/manage_campaign")
	public String manage_campaign(Model model,HttpSession session) {
		Long id = (Long)session.getAttribute("brand_id");
		System.out.println(id);

		List<Campaign> list = campaignRepository.findByBrandUserId(id);
		List<Application> applications = new ArrayList<>();
		List<Contract> contract = contractRepository.findAll();
		for (Campaign c : list) {
		    System.out.println("Campaign ID = " + c.getId());
	        List<Application> apps = applicationRepository.findByCampaignId(c.getId());
	        applications.addAll(apps);
		}
		List<User> user = new ArrayList<>();
		List<CreatorAccount> creator = new ArrayList<>();
		
		for (Application a : applications) {
		  User u = userRepository.findById(a.getKol().getId()).orElseThrow(() -> new UsernameNotFoundException("not found " + a.getKol().getId()));
		  creator.addAll(creator_accountsRepository.findByCreatorUser(u)); 
		  
		  user.add(u); 	
		}
		
		model.addAttribute("contract", contract);
		model.addAttribute("creator", creator);
		model.addAttribute("kol", user);
		model.addAttribute("applications", applications);
		return "Brand/manage_campaign";
	}
	@Transactional
	@PostMapping("/{id}/status")
	@ResponseBody
	public ResponseEntity<String> updateStatus(@PathVariable Long id,
	                                           @RequestParam("status") String statusRaw , HttpSession session) {
	    Application a = applicationRepository.findById(id)
	        .orElseThrow(() -> new IllegalArgumentException("Invalid id"));
		Long id1 = (Long)session.getAttribute("brand_id");
		User user = userRepository.findById(id1).orElseThrow();
	    
	    StatusApply status;
	    try {
	        status = StatusApply.valueOf(statusRaw.trim().toLowerCase()); // enum của bạn là lowercase
	    } catch (Exception e) {
	        return ResponseEntity.badRequest().body("Invalid status: " + statusRaw);
	    }
	    
	    
	    
	    Notify notify = new Notify();
	    notify.setReceiver(a.getKol());
	    notify.setSender(user);
	    notify.setContent(user.getProfile().getDisplayName()+" đã "+status+" "+a.getCampaign().getName());
	    a.setStatusApply(status);
	   
	    notifyRepository.save(notify);
	    
	    applicationRepository.save(a);
	    
	    return ResponseEntity.ok("OK");
	}
	@PostMapping("/followChart")
	public String Chart(){
		
		return "redirect:/viewChart";
	}
	@PostMapping("/hoanthanh")
	public String hoanthanh(HttpSession session, Model model,@RequestParam Long id_user,@RequestParam BigDecimal total,@RequestParam Long id) {
		   if (id_user == null || id == null || total == null) {
		        model.addAttribute("message", "Thiếu dữ liệu hợp đồng (id_user/total/id).");
		        return "redirect:/brand/Contract";
		    }
		Contract contract = contractRepository.findById(id).orElseThrow();
		contract.setStatusContract("Success");
		contractRepository.save(contract);
		User user = userRepository.findById(id_user).orElseThrow();
		Long brand_id = (Long)session.getAttribute("brand_id");
		User u = userRepository.findById(brand_id).orElseThrow();
		BigDecimal vi = user.getVi();
		vi=vi.add(total);
		user.setVi(vi);
		userRepository.save(user);
		Notify n = new Notify();
		n.setContent("Đã thanh toán hợp đồng có id là "+id);
		n.setSender(user);
		n.setReceiver(u);
		model.addAttribute("message", "Xác nhận đã hoàn thành");
		return "redirect:/brand/Contract";
	}
	@GetMapping("/viewChart")
	public String view(HttpSession session, Model model)
	        throws com.fasterxml.jackson.core.JsonProcessingException {

		Long id1 = (Long)session.getAttribute("brand_id");
	  

	    var list = applicationRepository.countByCampaign(id1);

	    var mapper = new com.fasterxml.jackson.databind.ObjectMapper();
	    model.addAttribute("statsJson", mapper.writeValueAsString(list)); // List -> JSON string
	    return "brand/my_chart";  // templates/brand/my_chart.html
	}
	@GetMapping("/viewcv/{id}")
	public String ViewCV(Model model, @PathVariable Long id) {
		System.out.println(id);
		kol_profile k = kol_profileRepository.findByUserId(id);
		model.addAttribute("cv", k);
		return "brand/viewcv";
	}
	
}
	
	

	
		
		
	
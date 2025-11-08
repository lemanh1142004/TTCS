package com.example.demo.Controller;

import java.math.BigDecimal;
import java.net.http.HttpHeaders;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.kafka.KafkaProperties.Admin;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.stereotype.Repository;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.Entity.Campaign;
import com.example.demo.Entity.Contract;
import com.example.demo.Entity.RequireNapTien;
import com.example.demo.Entity.User;
import com.example.demo.Entity.require_ruttien;
import com.example.demo.Enum.Role;
import com.example.demo.Repository.*;
import jakarta.websocket.server.PathParam;

@RequestMapping("/admin")
@Controller
public class AdminController {

    private final RequireNaptienRepository requireNaptienRepository;
	private final Require_ruttienRepository require_ruttienRepository;
    private final CampaignRepository campaignRepository;
    private final UserRepository userRepository;
    private final ContractRepository contractRepository;
    @Autowired
    public AdminController( RequireNaptienRepository requireNaptienRepository, Require_ruttienRepository require_ruttienRepository, ContractRepository contractRepository, CampaignRepository campaignRepository, UserRepository userRepository) {
    	this.campaignRepository = campaignRepository;
    	this.userRepository = userRepository;
    	this.contractRepository = contractRepository;
    	this.require_ruttienRepository = require_ruttienRepository;
    	this.requireNaptienRepository = requireNaptienRepository;
    }

		@GetMapping("/home")
		public String home(Model model) {
			List<Campaign> list = campaignRepository.findAll();
			System.out.println(">>> Campaigns size = " + list.size());
			List<User> list1 = userRepository.findAllByRoleNot(Role.admin);
			model.addAttribute("users", list1);
			
			model.addAttribute("campaigns", list);
			return "Admin/home";
		}
		@GetMapping("/campaigns")
		public String Campaign(Model model) {
			List<Campaign> list = campaignRepository.findAll();
			System.out.println(">>> Campaigns size = " + list.size());
			
			model.addAttribute("campaigns", list);
			return "Admin/campaigns";
		}
		@GetMapping("/users")
		public String Users(Model model) {
			List<User> list = userRepository.findAllByRoleNot(Role.admin);
			model.addAttribute("users", list);
			return "Admin/User";
		}
		
		@GetMapping("/contract")
		public String ContractAdmin(Model model) {
			List<Contract> c = contractRepository.findAll();
			model.addAttribute("contract", c);
			return "admin/contract";
			}
		@GetMapping("/contractReview/{id}")
		public String View(@PathVariable("id") Long id,Model model) {
		Contract c = contractRepository.findById(id).orElseThrow();
		model.addAttribute("contract", c);
			return "admin/ViewContract";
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
		  @GetMapping("/lock/{id}")
		  public String lock(@PathVariable Long id,Model model) {
		    var user = userRepository.findById(id).orElseThrow();
		    user.setIs_locked(1);
		    userRepository.save(user);
		    model.addAttribute("thongbao", "Đã khóa tài khoản");
		    return "redirect:/admin/users"; // 204
		  }
		  @GetMapping("/unlock/{id}")
		  public String Unlock(@PathVariable Long id,Model model) {
		    var user = userRepository.findById(id).orElseThrow();
		    user.setIs_locked(0);
		    userRepository.save(user);
		    model.addAttribute("thongbao", "Đã khóa tài khoản");
		    return "redirect:/admin/users"; // 204
		  }
		  
	@GetMapping("/financial")
	public String financial(Model model) {
		List<require_ruttien> ruttien = require_ruttienRepository.findAll();
		List<RequireNapTien> naptien = requireNaptienRepository.findAll();
		model.addAttribute("naptien", naptien);
		model.addAttribute("ruttien", ruttien);
		return "admin/financial";
	}
	@PostMapping("/withdraw/approve/{id}")
	public String approveWithdraw(@PathVariable Long id,
	                              @RequestParam BigDecimal amount) {
	    require_ruttien req = require_ruttienRepository.findById(id).orElseThrow();
	    req.setStatus("completed");
	    req.setUpdatedAt(LocalDateTime.now());
	    require_ruttienRepository.save(req);

	    System.out.println("Admin duyệt rút: " + amount);
	    return "redirect:/admin/financial";
	}
	@PostMapping("/withdraw/reject/{id}")
	public String rejectWithdraw(@PathVariable Long id,
	                              @RequestParam BigDecimal amount,
	                              @RequestParam Long user) {
	    require_ruttien req = require_ruttienRepository.findById(id).orElseThrow();
	    req.setStatus("false");
	    req.setUpdatedAt(LocalDateTime.now());
	    require_ruttienRepository.save(req);
	    User user_id = userRepository.findById(user).orElseThrow();
	    BigDecimal vi = user_id.getVi();
	    vi = vi.add(amount);
	    user_id.setVi(vi);
	    userRepository.save(user_id);
	    System.out.println("Admin hủy duyệt rút: " + amount);
	    return "redirect:/admin/financial";
	}
}


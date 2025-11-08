package com.example.demo.Controller;

import java.lang.reflect.Array;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.demo.DTO.Creator_ProfileDTO;
import com.example.demo.DTO.CvDTO;
import com.example.demo.DTO.ProfileDTO;
import com.example.demo.Entity.Application;
import com.example.demo.Entity.Campaign;
import com.example.demo.Entity.CreatorAccount;
import com.example.demo.Entity.Notify;
import com.example.demo.Entity.Profile;
import com.example.demo.Entity.User;
import com.example.demo.Entity.kol_profile;
import com.example.demo.Enum.Platform;
import com.example.demo.Enum.Role;
import com.example.demo.Enum.StatusApply;
import com.example.demo.Enum.StatusCP;
import com.example.demo.Repository.ApplicationRepository;
import com.example.demo.Repository.CampaignRepository;
import com.example.demo.Repository.ContractRepository;
import com.example.demo.Repository.ProfileRepository;
import com.example.demo.Repository.UserRepository;
import com.example.demo.Service.NotifyService;
import com.example.demo.Repository.Creator_accountsRepository;
import com.example.demo.Repository.Kol_profileRepository;
import com.example.demo.Repository.NotifyRepository;

import jakarta.servlet.http.HttpSession;
import jakarta.transaction.Transactional;
import com.example.demo.Entity.Contract;

@RequestMapping("/kol")
@Controller
public class KolController {
    private final CampaignRepository campaignRepository;
    private final UserRepository userRepository;
    private final ApplicationRepository applicationRepository;
   private final Kol_profileRepository kol_profileRepository;
    private final Creator_accountsRepository accountsRepository;
    private final ProfileRepository profileRepository;
    private final NotifyService notifyService;
    private final ContractRepository contractRepository;
    @Autowired
    public KolController(ContractRepository contractRepository,Kol_profileRepository kol_profileRepository, NotifyService notifyService, CampaignRepository campaignRepository,Creator_accountsRepository accountsRepository , UserRepository userRepository,ProfileRepository profileRepository, ApplicationRepository applicationRepository) {
    	this.campaignRepository = campaignRepository;
    	this.userRepository = userRepository;
    	this.profileRepository = profileRepository;
    	this.applicationRepository = applicationRepository;
    	this.accountsRepository = accountsRepository;
    	this.notifyService =notifyService;
    	this.kol_profileRepository = kol_profileRepository;
    	this.contractRepository = contractRepository;
    }
	@GetMapping("/viewcv/{id}")
	public String ViewCV(Model model, @PathVariable Long id) {
		System.out.println(id);
		kol_profile k = kol_profileRepository.findByUserId(id);
		model.addAttribute("cv", k);
		return "kol/viewCV";
	}
    @GetMapping("/home")
    public String home(Model model , @AuthenticationPrincipal org.springframework.security.core.userdetails.User principal , HttpSession session) {
	    User u = userRepository.findByEmail(principal.getUsername())
	    		.orElseThrow(() -> new UsernameNotFoundException("Không tìm thấy user"));
	    session.setAttribute("user", u.getId());
	    session.setAttribute("username", u.getEmail());
	    session.setAttribute("role", u.getRole());
	    System.out.println(session.getAttribute("role"));
	    System.out.println(session.getAttribute("username"));
        List<Campaign> list = campaignRepository.findByStatus(StatusCP.approved);
        session.getAttribute("user");
        System.out.println(">>> Campaigns size = " + list.size());
        if (!list.isEmpty()) {
            String a = list.get(0).getBrief();
            int s = a.indexOf(".");
            String result = (s != -1) ? a.substring(0, s+1) : a;
            model.addAttribute("firstBrief", result);
        }
    	User user = userRepository.findById(u.getId()).orElseThrow();

        List<Campaign> c = campaignRepository.findTop5ByOrderByIdDesc();
        List<Notify>thongbao= notifyService.Thongbao(u);
        System.out.println(thongbao.size());
        model.addAttribute("campaign5top", c);
       session.setAttribute("notify", thongbao.size());
       model.addAttribute("thongbao", thongbao);
        model.addAttribute("campaigns", list);
        List<Campaign> campaign = campaignRepository.findAll();
    	model.addAttribute("campaign", campaign);
    	model.addAttribute("user", user);
    	session.setAttribute("vi", user.getVi());

        return "Kol/home";
    }
	@GetMapping("/viewCampaign/{id}")
	public String viewcampaign(Model model , @PathVariable Long id,HttpSession session) {
		System.out.println(id);
		Long id_user =(Long) session.getAttribute("user");
		User user = userRepository.findById(id_user).orElseThrow();
		List<Campaign> campaign = campaignRepository.findTop5ByOrderByIdDesc();
		Campaign list= campaignRepository.findById(id).orElseThrow(()->new org.springframework.web.server.ResponseStatusException(
                org.springframework.http.HttpStatus.NOT_FOUND, "Campaign not found"));
		model.addAttribute("campaign", list);
		model.addAttribute("user", user);
		model.addAttribute("list_campaign", campaign);
		
		return "kol/ReviewCampaign";
	}
	@GetMapping("/profile/{id}")
	public String profile(@PathVariable Long id,Model model ) {
		User u = userRepository.findById(id).orElseThrow(()->new org.springframework.web.server.ResponseStatusException(
                org.springframework.http.HttpStatus.NOT_FOUND, "LÔĩ"));
		Profile profile = new Profile();
		if(u.getProfile().getBio()==null || u.getProfile().getDisplayName()==null||u.getProfile().getCity()==null) {
			model.addAttribute("creator_profile", new Creator_ProfileDTO());
			return "Kol/inputProfile";
		}
		List<CreatorAccount> creator = accountsRepository.findByCreatorUser(u);
		model.addAttribute("creator", creator);
		model.addAttribute("user",u );
	
		return "kol/profile";
	}
	@Transactional
	@PostMapping("/saveProfile")
	public String saveProfile(@ModelAttribute("creator_profile") Creator_ProfileDTO dto,
	                          HttpSession session, Model model) {

	    Long userId = (Long) session.getAttribute("user");
	    User u = userRepository.findById(userId)
	            .orElseThrow(() -> new org.springframework.web.server.ResponseStatusException(
	                    org.springframework.http.HttpStatus.NOT_FOUND, "Không tìm thấy user"));

	    // ====== Profile ======
	    Profile profile = u.getProfile();
	    if (profile == null) {
	        profile = new Profile();
	        profile.setUser(u); // mapping 1-1
	    }
	    profile.setDisplayName(dto.getDisplayName());
	    profile.setCity(dto.getCity());
	    profile.setBio(dto.getBio());
	    profileRepository.save(profile);

	    // ====== CreatorAccount ======
	    CreatorAccount creatorAccount = new CreatorAccount();
	    creatorAccount.setCreatorUser(u); // mapping ManyToOne
	    creatorAccount.setPlatform(Platform.valueOf(dto.getPlatform())); // enum
	    creatorAccount.setHandle(dto.getHandle());
	    creatorAccount.setFollowers(dto.getFollowers());
	    creatorAccount.setProfileUrl(dto.getProfileUrl());
	    accountsRepository.save(creatorAccount);

	    model.addAttribute("user", u);
	    model.addAttribute("profile", profile);
	    model.addAttribute("creatorAccount", creatorAccount);

	    return "Kol/profile";  // trả về view hiển thị profile
	}

	@PostMapping("/apply/{id}")
	@Transactional
	public String Apply(@PathVariable Long id,HttpSession session, Model model, @ModelAttribute("cv") CvDTO cv) {
		
		Long user = (Long)session.getAttribute("user");
		
		User u = userRepository.findById(user).orElseThrow(()->new org.springframework.web.server.ResponseStatusException(
                org.springframework.http.HttpStatus.NOT_FOUND, "LÔĩ"));
		kol_profile k = kol_profileRepository.findByUserId(user);
		if(k == null) {
			return "kol/cv";
		}
		Application application = new Application();
		Campaign c = campaignRepository.findById(id).orElseThrow(()->new org.springframework.web.server.ResponseStatusException(
                org.springframework.http.HttpStatus.NOT_FOUND, "LÔĩ"));
		
		
		application.setKol(u);
		application.setCampaign(c);
		application.setStatusApply(StatusApply.pending);
		application.setUpdatedAt(LocalDateTime.now());
		applicationRepository.save(application);
		model.addAttribute("success", "đã gửi đơn ứng tuyển");
		
		return "redirect:/kol/home";
	}	
	@GetMapping("/search/{keyword}")
	public String Searc(Model model,@PathVariable String keyword,HttpSession session) {
		System.out.println(keyword);
		List<Campaign> campaigns = campaignRepository.searchByKeyword(keyword);
		if(campaigns.size()!=0) {
			model.addAttribute("campaignsSearch", campaigns);
			session.setAttribute("search", "true");
			return "kol/home";
		}
        List<Campaign> list = campaignRepository.findByStatus(StatusCP.approved);
        
		 if (!list.isEmpty()) {
	            String a = list.get(0).getBrief();
	            int s = a.indexOf(".");
	            String result = (s != -1) ? a.substring(0, s+1) : a;
	            model.addAttribute("firstBrief", result);
	        }
	        model.addAttribute("campaigns", list);
		session.setAttribute("search", Boolean.FALSE);
		return "kol/home";
		
	}
	@GetMapping("/filter")
	public String Search(  @RequestParam(required = false) String field,
	        @RequestParam(required = false) String salary,
	        @RequestParam(required = false) String location,Model model,HttpSession session
	     ) {
		if(salary!=" ") {
			
		}
		String keyword = field+" "+salary+" "+location;
		keyword = keyword.strip().replaceAll("\\s+", " ");
		System.out.println(keyword);
		
		List<Campaign> campaigns = campaignRepository.searchByKeyword(keyword);
		if(campaigns.size()!=0) {
			model.addAttribute("campaignsSearch", campaigns);
			session.setAttribute("search", "true");
			return "kol/home";
		}
        List<Campaign> list = campaignRepository.findByStatus(StatusCP.approved);
        System.out.println("size" + campaigns.size());
		 if (!list.isEmpty()) {
	            String a = list.get(0).getBrief();
	            int s = a.indexOf(".");
	            String result = (s != -1) ? a.substring(0, s+1) : a;
	            model.addAttribute("firstBrief", result);
	        }
	        model.addAttribute("campaigns", list);
		session.setAttribute("search", Boolean.FALSE);
		
		return "kol/home";
	}
	@GetMapping("/cv")
	public String CV(Model model, @ModelAttribute("cv") CvDTO cv, HttpSession session) {
	    Long userId = (Long) session.getAttribute("user");
	    User u = userRepository.findById(userId).orElseThrow(
	            () -> new org.springframework.web.server.ResponseStatusException(
	                    org.springframework.http.HttpStatus.NOT_FOUND, "Không tìm thấy user"));
	    kol_profile k = kol_profileRepository.findByUser_Id(userId);
	    CvDTO dto;
	    if (k != null) {
	        dto = toDto(k);  // map entity -> dto (đoạn dưới)
	    } else {
	        dto = new CvDTO();              // chưa có thì form rỗng
	     
	    }

		model.addAttribute("cv",dto);
		return "kol/cv";
	}
	private CvDTO toDto(kol_profile k) {
	    CvDTO dto = new CvDTO();
	    dto.setUsername(k.getFullname());
	    dto.setBirthday(k.getDob());
	    dto.setPhone(k.getPhone());
	    dto.setMainSocial(k.getMainSocial());
	    dto.setAbout(k.getAbout());
	    dto.setSkills(k.getSkills());
	    dto.setExperience(k.getExperience());
	    dto.setAwards(k.getAwards());
	    dto.setFollowers(k.getFollowers());
	    dto.setAccount(k.getAccount());
	    dto.setPlatform(k.getPlatform());
	    dto.setEmail(k.getEmail());
	    return dto;
	}
	@PostMapping("/sendCV")
	@Transactional
	public String sendCV(@ModelAttribute("cv") CvDTO cv, HttpSession session,
	                     RedirectAttributes ra) {

	    Long userId = (Long) session.getAttribute("user");
	    if (userId == null) {
	        ra.addFlashAttribute("error", "Bạn chưa đăng nhập.");
	        return "redirect:/Auth/login";
	    }

	    User u = userRepository.findById(userId).orElseThrow(
	            () -> new org.springframework.web.server.ResponseStatusException(
	                    org.springframework.http.HttpStatus.NOT_FOUND, "Không tìm thấy user"));

	    // lấy hồ sơ hiện có (nếu có)
	    kol_profile k = kol_profileRepository.findByUser_Id(userId);
	    if (k == null) {
	        k = new kol_profile();
	        k.setUser(u);                              
	        k.setCreatedAt(java.time.LocalDateTime.now());
	    }

	    // map dữ liệu từ DTO
	    k.setFullname(cv.getUsername());
	    k.setDob(cv.getBirthday());               
	    k.setPhone(cv.getPhone());
	    k.setMainSocial(cv.getMainSocial());
	    k.setAbout(cv.getAbout());
	    k.setSkills(cv.getSkills());
	    k.setExperience(cv.getExperience());
	    k.setAwards(cv.getAwards());
	    k.setAccount(cv.getAccount());
	    k.setFollowers(cv.getFollowers());
	    k.setEmail(cv.getEmail());
	    k.setPlatform(cv.getPlatform());
	    k.setUpdatedAt(java.time.LocalDateTime.now());

	    kol_profileRepository.save(k);            

	    ra.addFlashAttribute("success", "Đã lưu CV thành công!");
	    return "redirect:/kol/home";                  
	}
	@GetMapping("/contract")
	public String Contract(Model model, HttpSession session) {
		Long id  = (Long) session.getAttribute("user");
		List<Contract> user = contractRepository.findByKolUserId(id);
		
		
		model.addAttribute("contract", user);
		return "kol/contractKOL";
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
	@PostMapping("/contract/confirm/{id}")
	public String confirmContract(@PathVariable Long id, RedirectAttributes redirect) {
	    Contract c = contractRepository.findById(id)
	        .orElseThrow(() -> new IllegalArgumentException("Không tìm thấy hợp đồng ID=" + id));
	    c.setStatusContract("ACTIVE");
	    contractRepository.save(c);
	    redirect.addFlashAttribute("message", "Xác nhận thành công!, Hợp đồng bắt đầu có hiệu lực");
	    return "redirect:/kol/contract"; // quay lại danh sách 
	}

	
}

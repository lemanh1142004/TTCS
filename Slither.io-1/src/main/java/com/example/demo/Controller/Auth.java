package com.example.demo.Controller;
import com.example.demo.Repository.UserRepository;
import com.example.demo.Service.RegisterService;

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.User;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.DTO.RegisterDTO;

@Controller
@RequestMapping("/Auth")
public class Auth {

  private final RegisterService registerService;
	@Autowired
	public Auth(RegisterService registerService) {
		this.registerService = registerService;
	}
	
	@GetMapping("/register")
	public String showRegisterForm(Model model) {
	    model.addAttribute("RegisterDTO", new RegisterDTO());
	    return "Clien/Register";
	}
	@ResponseBody
	@PostMapping("/register1")
	 public RegisterDTO register(@Valid @RequestBody RegisterDTO req) {
		registerService.Creator(req);
        
        return req; // frontend alert(data.email)
    }
	  @GetMapping("/login")
	  public String loginPage() {
		 
	    return "Clien/Login"; // trả về template login.html
	  }	
	
}



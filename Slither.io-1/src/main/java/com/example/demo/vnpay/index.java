package com.example.demo.vnpay;

import java.io.UnsupportedEncodingException;


import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.springframework.web.servlet.view.RedirectView;



import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/vnpay/template")



public class index {
	 

	 @GetMapping("/index")
	    public String showIndexPage() {
	        return "vnpay/index"; // trả về file templates/index.html nếu dùng Thymeleaf
	    }
	    @GetMapping("/vnpay_pay")
	    public String showPaymentPage() {
	        return "vnpay/vnpay_pay"; // --> file templates/vnpay/pay.html
	    }
	    
}


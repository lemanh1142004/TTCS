// com/example/demo/security/RoleBasedSuccessHandler.java
package com.example.demo.Service;

import jakarta.servlet.http.*;
import jakarta.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import com.example.demo.Enum.Status;
import com.example.demo.Repository.UserRepository;

import java.beans.Transient;
import java.io.IOException;

@Component
public class RoleSuccessHandle implements AuthenticationSuccessHandler {
	@Autowired
	UserRepository repository;
	
	public RoleSuccessHandle(UserRepository repository) {
	this.repository = repository;	
	}
	@Transactional
	@Override
	public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response,
			Authentication authentication) throws IOException {
		String target = "/"; // fallback
		// In ra tất cả roles của user
		User springUser = (User) authentication.getPrincipal();
        String email = springUser.getUsername();
        
        System.out.println("== Current Roles ==");
		authentication.getAuthorities().forEach(a -> System.out.println(a.getAuthority()));
		 com.example.demo.Entity.User user = repository.findByEmail(email).orElseThrow();
		 user.setStatus(Status.active);
		    if (user.getIs_locked() == 1) {
	            // Huỷ session hiện tại (đảm bảo đăng xuất)
	            request.getSession().invalidate();

	            // Redirect lại trang login với thông báo lỗi
	            response.sendRedirect(request.getContextPath() + "/login?error=locked");
	            return;
	        }
		 repository.save(user);
		if (has(authentication, "ROLE_admin"))
			target = "/admin/home";
		else if (has(authentication, "ROLE_brand"))
			target = "/brand/home";
		else if (has(authentication, "ROLE_kol"))
			target = "/kol/home";

		response.sendRedirect(request.getContextPath() + target);
	}

	private boolean has(Authentication auth, String role) {
		for (GrantedAuthority ga : auth.getAuthorities()) {
			if (ga.getAuthority().equals(role))
				return true;
		}
		return false;
	}
}

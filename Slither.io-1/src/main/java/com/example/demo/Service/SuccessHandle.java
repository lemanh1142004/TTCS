	package com.example.demo.Service;
	
	import javax.management.RuntimeErrorException;

import org.springframework.security.authentication.AuthenticationServiceException;
import org.springframework.security.authentication.LockedException;
import org.springframework.security.core.userdetails.UserDetails;
	
	
	import org.springframework.security.core.userdetails.UserDetailsService;
	import org.springframework.security.core.userdetails.UsernameNotFoundException;
	import org.springframework.stereotype.Service;
	
	import com.example.demo.Entity.Campaign;
	import com.example.demo.Entity.User;
import com.example.demo.Enum.Status;
import com.example.demo.Repository.UserRepository;
	
	import jakarta.servlet.http.HttpSession;
	
	@Service
	public class SuccessHandle implements UserDetailsService{
		private final UserRepository userRepository;
		public SuccessHandle(UserRepository userRepository) {
			this.userRepository=userRepository;
		}
		@Override
		public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
			
			User u = userRepository.findByEmail(username)
			        .orElseThrow(() -> new UsernameNotFoundException("Không tìm thấy user: " + username));
			String Auth = "ROLE_"+u.getRole().name();
			if(u.getIs_locked()==1) {
		        throw new LockedException("Tài khoản của bạn đã bị khóa!");
			}
			if(Status.active.equals(u.getStatus())) {
		        throw new AuthenticationServiceException("Tài khoản đang được đăng nhập ở nơi khác!");
			}
			
			return org.springframework.security.core.userdetails.User
					.withUsername(username)
					.password(u.getPassword_hash())
					.authorities(Auth)
					.build();
			
		}
		
	}

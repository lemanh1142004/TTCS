package com.example.demo.Service;

import java.time.LocalDateTime;


import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.demo.DTO.RegisterDTO;
import com.example.demo.Entity.Profile;
import com.example.demo.Entity.User;
import com.example.demo.Enum.Role;
import com.example.demo.Enum.Status;
import com.example.demo.Repository.ProfileRepository;
import com.example.demo.Repository.UserRepository;

import jakarta.transaction.Transactional;

@Service
public class RegisterService {
	private final ProfileRepository profileRepository;
	private final UserRepository userRepository;
	private final PasswordEncoder passwordEndcoder;
	public RegisterService(UserRepository userRepository , PasswordEncoder passwordEndcoder, ProfileRepository profileRepository) {
		this.userRepository = userRepository;
		this.passwordEndcoder = passwordEndcoder;
		this.profileRepository = profileRepository;
	}
@Transactional
	public User Creator(RegisterDTO dto) {
		  Role role =Role.valueOf(dto.getRole()); 
		  if(userRepository.existsByEmail(dto.getEmail())) {
			  throw new IllegalArgumentException("Email đã tồn tại");
		  }
		  User user = new User();
		  user.setEmail(dto.getEmail());
		  user.setPassword_hash(passwordEndcoder.encode(dto.getPassword()));
		  user.setCreated_at(LocalDateTime.now());
		  if("kol".equals(dto.getRole())) {
			  user.setRole(Role.kol);
		  }
		  else {
			  user.setRole(Role.brand);
		  }
		  
		  user.setStatus(Status.active);
		  
		  Profile profile = new Profile();
		  profile.setUser(user);
		  profile.setDisplayName(dto.getProfile());
		  profileRepository.save(profile);
		  
		  return userRepository.save(user);
	}
	
}

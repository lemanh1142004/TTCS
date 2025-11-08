package com.example.demo.DTO;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public class RegisterDTO {
	@Email(message = "Email không hợp lệ ")
	@NotBlank(message = "Email không được để trống")
	private String email;
	private String password;
	private String role;
	private String profile;
	public RegisterDTO(
			@Email(message = "Email không hợp lệ ") @NotBlank(message = "Email không được để trống") String email,
			String password, String role, String profile) {
		super();
		this.email = email;
		this.password = password;
		this.role = role;
		this.profile = profile;
	}
	public String getProfile() {
		return profile;
	}
	public void setProfile(String profile) {
		this.profile = profile;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public String getRole() {
		return role;
	}
	public void setRole(String role) {
		this.role = role;
	}
	public RegisterDTO(String email, String password, String role) {
		super();
		this.role = role;
		this.email = email;
		this.password = password;
	}
	public RegisterDTO() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
}

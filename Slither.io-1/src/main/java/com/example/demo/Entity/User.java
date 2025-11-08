package com.example.demo.Entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.example.demo.Enum.Role;
import com.example.demo.Enum.Status;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "users")
public class User {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	@Column(unique = true)
	private String email;
	private String password_hash;
	@Enumerated(EnumType.STRING)
	private Role role;
	@Enumerated(EnumType.STRING)
	private Status status;
	private LocalDateTime created_at;
	@OneToOne(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
	private Profile profile;

	private int is_locked;
	@Column(name = "vi")
	private BigDecimal  vi;

	public BigDecimal  getVi() {
		return vi;
	}

	public void setVi(BigDecimal vi) {
		this.vi = vi;
	}

	public int getIs_locked() {
		return is_locked;
	}

	public void setIs_locked(int is_locked) {
		this.is_locked = is_locked;
	}

	public Profile getProfile() {
		return profile;
	}

	public void setProfile(Profile profile) {
		this.profile = profile;
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPassword_hash() {
		return password_hash;
	}

	public void setPassword_hash(String password_hash) {
		this.password_hash = password_hash;
	}

	public Role getRole() {
		return role;
	}

	public void setRole(Role role) {
		this.role = role;
	}

	public Status getStatus() {
		return status;
	}

	public void setStatus(Status status) {
		this.status = status;
	}

	public LocalDateTime getCreated_at() {
		return created_at;
	}

	public void setCreated_at(LocalDateTime created_at) {
		this.created_at = created_at;
	}

	public User(Profile profile, long id, String email, String password_hash, Role role, Status status,
			LocalDateTime created_at) {
		super();
		this.profile = profile;
		this.id = id;
		this.email = email;
		this.password_hash = password_hash;
		this.role = role;
		this.status = status;
		this.created_at = created_at;
	}

	public User() {
		super();
		// TODO Auto-generated constructor stub
	}

}

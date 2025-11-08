package com.example.demo.Entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "contract")
public class Contract {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(name = "kol_user_id")
	private Long kolUserId;

	@Column(name = "brand_user_id")
	private Long brandUserId;

	@Column(name = "created_at", insertable = false, updatable = false, columnDefinition = "timestamp default current_timestamp")
	private LocalDateTime createdAt;

	@Column(name = "updated_at", insertable = false, updatable = false, columnDefinition = "timestamp default current_timestamp on update current_timestamp")
	private LocalDateTime updatedAt;

	@Lob
	@Column(name = "file1", columnDefinition = "LONGBLOB")
	private byte[] file1;
	
	@Column(name = "status_contract")
	private String StatusContract;
	
	@Column(name = "campaign_id")
	private Long campaign_id;
	
	@Column(name = "campaign_name")
	private String campaign_name;
	@Column(name="total")
	private Long total;
	public Long getTotal() {
		return total;
	}

	public void setTotal(Long total) {
		this.total = total;
	}

	public Long getCampaign_id() {
		return campaign_id;
	}

	public void setCampaign_id(Long campaign_id) {
		this.campaign_id = campaign_id;
	}

	public String getCampaign_name() {
		return campaign_name;
	}

	public void setCampaign_name(String campaign_name) {
		this.campaign_name = campaign_name;
	}

	public String getStatusContract() {
		return StatusContract;
	}

	public void setStatusContract(String statusContract) {
		StatusContract = statusContract;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Long getKolUserId() {
		return kolUserId;
	}

	public void setKolUserId(Long kolUserId) {
		this.kolUserId = kolUserId;
	}

	public Long getBrandUserId() {
		return brandUserId;
	}

	public void setBrandUserId(Long brandUserId) {
		this.brandUserId = brandUserId;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

	public LocalDateTime getUpdatedAt() {
		return updatedAt;
	}

	public void setUpdatedAt(LocalDateTime updatedAt) {
		this.updatedAt = updatedAt;
	}

	public byte[] getFile1() {
		return file1;
	}

	public void setFile1(byte[] file1) {
		this.file1 = file1;
	}

}

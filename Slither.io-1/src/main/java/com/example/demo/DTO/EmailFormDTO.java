package com.example.demo.DTO;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import org.springframework.web.multipart.MultipartFile;

public class EmailFormDTO {

	@NotBlank(message = "Vui lòng nhập email người nhận.")
	@Email(message = "Email không hợp lệ.")
	private String to;

	@NotBlank(message = "Vui lòng nhập tiêu đề.")
	private String subject;

	private String htmlBody = "<b>Đính kèm hợp đồng PDF</b>";
	
	private String name;
	
	private Long campaign_id;
	private Long total;
	
	public Long getTotal() {
		return total;
	}

	public void setTotal(Long total) {
		this.total = total;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Long getCampaign_id() {
		return campaign_id;
	}

	public void setCampaign_id(Long brandId) {
		campaign_id = brandId;
	}

	private MultipartFile file; // bind trực tiếp từ form

	// getters/setters
	public String getTo() {
		return to;
	}

	public void setTo(String to) {
		this.to = to;
	}

	public String getSubject() {
		return subject;
	}

	public void setSubject(String subject) {
		this.subject = subject;
	}

	public String getHtmlBody() {
		return htmlBody;
	}

	public void setHtmlBody(String htmlBody) {
		this.htmlBody = htmlBody;
	}

	public MultipartFile getFile() {
		return file;
	}

	public void setFile(MultipartFile file) {
		this.file = file;
	}
}

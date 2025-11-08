package com.example.demo.DTO;

import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;

public class CampaignDTO {
	private String name ;
	private Long budget_cents;
	private String yeucau;
	private String currency;
	private String brief;
	public String getBrief() {
		return brief;
	}
	public CampaignDTO(String name, Long budget_cents, String currency, String brief, LocalDate end_date,
			LocalDate start_date) {
		super();
		this.name = name;
		this.budget_cents = budget_cents;
		this.currency = currency;
		this.brief = brief;
		this.end_date = end_date;
		this.start_date = start_date;
	}
	public void setBrief(String brief) {
		this.brief = brief;
	}
	private LocalDate end_date;
	private LocalDate start_date;
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	
	public String getYeucau() {
		return yeucau;
	}
	public void setYeucau(String yeucau) {
		this.yeucau = yeucau;
	}
	public Long getBudget_cents() {
		return budget_cents;
	}
	public void setBudget_cents(Long budget_cents) {
		this.budget_cents = budget_cents;
	}
	public String getCurrency() {
		return currency;
	}
	public void setCurrency(String currency) {
		this.currency = currency;
	}
	public LocalDate getEnd_date() {
		return end_date;
	}
	public void setEnd_date(LocalDate end_date) {
		this.end_date = end_date;
	}
	public LocalDate getStart_date() {
		return start_date;
	}
	public void setStart_date(LocalDate start_date) {
		this.start_date = start_date;
	}
	public CampaignDTO( String name,  Long budget_cents,  String currency,
			 LocalDate end_date,  LocalDate start_date) {
		super();
		this.name = name;
		this.budget_cents = budget_cents;
		this.currency = currency;
		this.end_date = end_date;
		this.start_date = start_date;
	}
	public CampaignDTO() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
	
	
}

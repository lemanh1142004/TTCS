package com.example.demo.Entity;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.example.demo.Enum.State;
import com.example.demo.Enum.StatusCP;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.ForeignKey;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "campaigns")
public class Campaign {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Enumerated(EnumType.STRING)
    private StatusCP status;
    public Campaign(Long id, StatusCP status, User brandUser, String name, Long budgetCents, String currency,
			LocalDate startDate, LocalDate endDate, String brief, State state,BigDecimal deposit ) {
		super();
		this.id = id;
		this.status = status;
		this.brandUser = brandUser;
		this.name = name;
		this.budgetCents = budgetCents;
		this.currency = currency;
		this.startDate = startDate;
		this.endDate = endDate;
		this.brief = brief;
		this.state = state;
		this.deposit = deposit;
	}
    private BigDecimal deposit;
    public BigDecimal getDeposit() {
		return deposit;
	}

	public void setDeposit(BigDecimal deposit) {
		this.deposit = deposit;
	}
	private State state;

	public State getState() {
		return state;
	}

	public void setState(State state) {
		this.state = state;
	}

	public StatusCP getStatus() {
		return status;
	}
	

	public void setStatus(StatusCP status) {
		this.status = status;
	}

	@ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "brand_user_id", nullable = false,
                foreignKey = @ForeignKey(name = "fk_campaign_brand"))
    private User brandUser;

    @Column(nullable = false, length = 255)
    private String name;
    @Column(name = "yeu_cau")
    private String yeucau;

    public String getYeucau() {
		return yeucau;
	}

	public void setYeucau(String yeucau) {
		this.yeucau = yeucau;
	}
	@Column(name = "budget_cents")
    private Long budgetCents;

    @Column(nullable = false, length = 3)
    private String currency = "VND";

    @Column(name = "start_date")
    private LocalDate startDate;

    @Column(name = "end_date")
    private LocalDate endDate;

    @Column(columnDefinition = "TEXT")
    private String brief;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public User getBrandUser() {
		return brandUser;
	}

	public void setBrandUser(User brandUser) {
		this.brandUser = brandUser;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Long getBudgetCents() {
		return budgetCents;
	}

	public void setBudgetCents(Long budgetCents) {
		this.budgetCents = budgetCents;
	}

	public String getCurrency() {
		return currency;
	}

	public void setCurrency(String currency) {
		this.currency = currency;
	}

	public LocalDate getStartDate() {
		return startDate;
	}

	public void setStartDate(LocalDate startDate) {
		this.startDate = startDate;
	}

	public LocalDate getEndDate() {
		return endDate;
	}

	public void setEndDate(LocalDate endDate) {
		this.endDate = endDate;
	}

	public String getBrief() {
		return brief;
	}

	public void setBrief(String brief) {
		this.brief = brief;
	}

	public Campaign(Long id, User brandUser, String name, Long budgetCents, String currency, LocalDate startDate,
			LocalDate endDate, String brief,String yeucau) {
		super();
		this.id = id;
		this.brandUser = brandUser;
		this.name = name;
		this.budgetCents = budgetCents;
		this.currency = currency;
		this.startDate = startDate;
		this.endDate = endDate;
		this.brief = brief;
		this.yeucau =yeucau;
	}

	public Campaign() {
		super();
		// TODO Auto-generated constructor stub
	}
    
}

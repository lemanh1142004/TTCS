package com.example.demo.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.ForeignKey;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "packages")
public class Package {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "creator_user_id", nullable = false,
                foreignKey = @ForeignKey(name = "fk_pkg_user"))
    private User creatorUser;

    @Column(nullable = false, length = 255)
    private String title;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(name = "price_cents", nullable = false)
    private Long priceCents;

    @Column(nullable = false, length = 3)
    private String currency = "VND";

    @Column(name = "delivery_days", nullable = false)
    private Integer deliveryDays = 7;

    @Column(name = "revisions_max", nullable = false)
    private Integer revisionsMax = 1;

    @Column(nullable = false)
    private Boolean active = true;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public User getCreatorUser() {
		return creatorUser;
	}

	public void setCreatorUser(User creatorUser) {
		this.creatorUser = creatorUser;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public Long getPriceCents() {
		return priceCents;
	}

	public void setPriceCents(Long priceCents) {
		this.priceCents = priceCents;
	}

	public String getCurrency() {
		return currency;
	}

	public void setCurrency(String currency) {
		this.currency = currency;
	}

	public Integer getDeliveryDays() {
		return deliveryDays;
	}

	public void setDeliveryDays(Integer deliveryDays) {
		this.deliveryDays = deliveryDays;
	}

	public Integer getRevisionsMax() {
		return revisionsMax;
	}

	public void setRevisionsMax(Integer revisionsMax) {
		this.revisionsMax = revisionsMax;
	}

	public Boolean getActive() {
		return active;
	}

	public void setActive(Boolean active) {
		this.active = active;
	}

	public Package(Long id, User creatorUser, String title, String description, Long priceCents, String currency,
			Integer deliveryDays, Integer revisionsMax, Boolean active) {
		super();
		this.id = id;
		this.creatorUser = creatorUser;
		this.title = title;
		this.description = description;
		this.priceCents = priceCents;
		this.currency = currency;
		this.deliveryDays = deliveryDays;
		this.revisionsMax = revisionsMax;
		this.active = active;
	}

	public Package() {
		super();
		// TODO Auto-generated constructor stub
	}
    
}
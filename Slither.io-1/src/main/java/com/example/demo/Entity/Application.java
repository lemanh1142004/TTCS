package com.example.demo.Entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

import com.example.demo.Enum.StatusApply;

@Entity
@Table(name = "applications")
public class Application {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // campaign mà KOL ứng tuyển
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "campaign_id", nullable = false)
    private Campaign campaign;

    // user KOL (người ứng tuyển)
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "kol_user_id", nullable = false)
    private User kol;


    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private StatusApply statusApply = StatusApply.pending;

    @Column(name = "created_at", nullable = false,
            columnDefinition = "DATETIME DEFAULT CURRENT_TIMESTAMP")
    private LocalDateTime createdAt = LocalDateTime.now();

    @Column(name = "updated_at", nullable = false,
            columnDefinition = "DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP")
    private LocalDateTime updatedAt = LocalDateTime.now();

    // ===== Getter & Setter =====
    public Long getId() {
        return id;
    }

    public Campaign getCampaign() {
        return campaign;
    }

    public void setCampaign(Campaign campaign) {
        this.campaign = campaign;
    }

    public User getKol() {
        return kol;
    }

    public void setKol(User kol) {
        this.kol = kol;
    }

  

    public StatusApply getStatusApply() {
        return statusApply;
    }


	public void setStatusApply(StatusApply status) {
        this.statusApply = status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
    

    public Application() {
		super();
		// TODO Auto-generated constructor stub
	}


	// ===== Enum Status =====
  
}

package com.example.demo.Entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "require_ruttien")
public class require_ruttien {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "user_id", nullable = false)
    private Long userId;

    // Số tiền rút
    @Column(nullable = false, precision = 15, scale = 2)
    private BigDecimal amount;

    // Tên ngân hàng
    @Column(name = "bank_name", nullable = false, length = 100)
    private String bankName;

    // Tên chủ tài khoản
    @Column(name = "bank_account_name", nullable = false, length = 100)
    private String bankAccountName;
    
    @Column(name="bank_number")
    private String bank_number;

    public String getBank_number() {
		return bank_number;
	}

	public void setBank_number(String bank_number) {
		this.bank_number = bank_number;
	}

	// Trạng thái rút tiền (pending, completed, rejected, ...)
    @Column(nullable = false, length = 20)
    private String status;

    // Thời gian tạo đơn rút
    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    // Thời gian cập nhật trạng thái (hoặc xử lý)
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    // ===== Constructors =====
    public require_ruttien() {
        this.createdAt = LocalDateTime.now();
        this.status = "pending";
    }

    // ===== Getters & Setters =====
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public String getBankName() {
        return bankName;
    }

    public void setBankName(String bankName) {
        this.bankName = bankName;
    }

    public String getBankAccountName() {
        return bankAccountName;
    }

    public void setBankAccountName(String bankAccountName) {
        this.bankAccountName = bankAccountName;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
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
}

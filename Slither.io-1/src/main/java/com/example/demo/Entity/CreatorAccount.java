package com.example.demo.Entity;

import com.example.demo.Enum.Platform;

import jakarta.persistence.*;

@Entity
@Table(
    name = "creator_accounts",
    uniqueConstraints = {
        @UniqueConstraint(columnNames = {"creator_user_id", "platform"})
    }
)
public class CreatorAccount {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Quan hệ ManyToOne tới User (role = kol)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "creator_user_id", nullable = false)
    private User creatorUser;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Platform platform; // tiktok, instagram, youtube

    @Column(nullable = false, length = 255)
    private String handle;

    @Column(nullable = false)
    private Long followers = 0L;

    @Column(columnDefinition = "TEXT")
    private String profileUrl;

    // =========================
    // Constructors
    // =========================
    public CreatorAccount() {
    }

    public CreatorAccount(Long id, User creatorUser, Platform platform, String handle, Long followers, String profileUrl) {
        this.id = id;
        this.creatorUser = creatorUser;
        this.platform = platform;
        this.handle = handle;
        this.followers = followers;
        this.profileUrl = profileUrl;
    }

    // =========================
    // Getters & Setters
    // =========================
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

    public Platform getPlatform() {
        return platform;
    }

    public void setPlatform(Platform platform) {
        this.platform = platform;
    }

    public String getHandle() {
        return handle;
    }

    public void setHandle(String handle) {
        this.handle = handle;
    }

    public Long getFollowers() {
        return followers;
    }

    public void setFollowers(Long followers) {
        this.followers = followers;
    }

    public String getProfileUrl() {
        return profileUrl;
    }

    public void setProfileUrl(String profileUrl) {
        this.profileUrl = profileUrl;
    }
}

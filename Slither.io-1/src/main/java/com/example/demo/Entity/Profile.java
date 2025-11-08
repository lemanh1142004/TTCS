package com.example.demo.Entity;

import jakarta.persistence.*;

@Entity
@Table(name = "profiles")
public class Profile {

    @Id
    @Column(name = "user_id")
    private Long userId;

    @OneToOne
    @MapsId   // dùng user_id làm luôn khóa chính, map với User.id
    @JoinColumn(name = "user_id")
    private User user;

    @Column(name = "display_name")
    private String displayName;
  
	private String city;

    @Column(columnDefinition = "TEXT")
    private String bio;

    @Column(name = "avatar_url", columnDefinition = "TEXT")
    private String avatarUrl;

    // ================== CONSTRUCTOR ==================
    public Profile() {}

    public Profile(User user, String displayName) {
        this.user = user;
        this.displayName = displayName;
    }

    // ================== GETTER & SETTER ==================
    public Long getUserId() { return userId; }

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }

    public String getDisplayName() { return displayName; }
    public void setDisplayName(String displayName) { this.displayName = displayName; }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public String getBio() { return bio; }
    public void setBio(String bio) { this.bio = bio; }

    public String getAvatarUrl() { return avatarUrl; }
    public void setAvatarUrl(String avatarUrl) { this.avatarUrl = avatarUrl; }
}

package com.example.demo.DTO;

import java.time.LocalDate;

import org.springframework.format.annotation.DateTimeFormat;

public class CvDTO {

    private String username;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate birthday;

    private String phone;
    private String email;
    private String mainSocial; // link mạng xã hội chính
    private String about;      // giới thiệu bản thân
    private String platform;   // nền tảng
    private String account;    // tài khoản
    private Long followers; // số followers
    private String experience; // kinh nghiệm hợp tác
    private String skills;     // kỹ năng
    private String awards;     // thành tích

    // --- GETTER & SETTER ---

    public String getUsername() {
        return username;
    }
    public void setUsername(String username) {
        this.username = username;
    }

    public LocalDate getBirthday() {
        return birthday;
    }
    public void setBirthday(LocalDate birthday) {
        this.birthday = birthday;
    }

    public String getPhone() {
        return phone;
    }
    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }

    public String getMainSocial() {
        return mainSocial;
    }
    public void setMainSocial(String mainSocial) {
        this.mainSocial = mainSocial;
    }

    public String getAbout() {
        return about;
    }
    public void setAbout(String about) {
        this.about = about;
    }

    public String getPlatform() {
        return platform;
    }
    public void setPlatform(String platform) {
        this.platform = platform;
    }

    public String getAccount() {
        return account;
    }
    public void setAccount(String account) {
        this.account = account;
    }

    public Long getFollowers() {
        return followers;
    }
    public void setFollowers(Long followers) {
        this.followers = followers;
    }

    public String getExperience() {
        return experience;
    }
    public void setExperience(String experience) {
        this.experience = experience;
    }

    public String getSkills() {
        return skills;
    }
    public void setSkills(String skills) {
        this.skills = skills;
    }

    public String getAwards() {
        return awards;
    }
    public void setAwards(String awards) {
        this.awards = awards;
    }
}

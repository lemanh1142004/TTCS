package com.example.demo.DTO;
public class Creator_ProfileDTO {

    // ====== Profiles ======
    private String displayName; 
    private String city;
    private String bio;

    // ====== Creator Accounts ======
    private String platform;     // tiktok / instagram / youtube
    private String handle;       // username
    private Long followers;      // số follower
    private String profileUrl;   // link MXH

    // ====== Getters & Setters ======
    public String getDisplayName() {
        return displayName;
    }
    public void setDisplayName(String displayName) {
        this.displayName = displayName;
    }

    public String getCity() {
        return city;
    }
    public void setCity(String city) {
        this.city = city;
    }

    public String getBio() {
        return bio;
    }
    public void setBio(String bio) {
        this.bio = bio;
    }

    public String getPlatform() {
        return platform;
    }
    public void setPlatform(String platform) {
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
	public Creator_ProfileDTO(String displayName, String city, String bio, String platform, String handle,
			Long followers, String profileUrl) {
		super();
		this.displayName = displayName;
		this.city = city;
		this.bio = bio;
		this.platform = platform;
		this.handle = handle;
		this.followers = followers;
		this.profileUrl = profileUrl;
	}
	public Creator_ProfileDTO() {
		super();
		// TODO Auto-generated constructor stub
	}
    
}

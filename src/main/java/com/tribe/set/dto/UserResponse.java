package com.tribe.set.dto;

import java.time.LocalDateTime;

import com.tribe.set.Entity.User;

public class UserResponse {

    private Long userID;
    private String name;
    private String email;
    private String role;
    private String district;
    private String taluka;
    private String village;
    private Boolean active;
    private LocalDateTime createdAt;
    // NO password field !

    public static UserResponse from(User user) {
        UserResponse res = new UserResponse();
        res.userID = user.getUserID();
        res.name = user.getName();
        res.email = user.getEmail();
        res.role = user.getRole().name();
        res.district = user.getDistrict();
        res.taluka = user.getTaluka();
        res.village = user.getVillage();
        res.active = user.getActive();
        res.createdAt = user.getCreatedAt();
        return res;
    }

    // Getters and Setters
    public Long getUserID() { return userID; }
    public void setUserID(Long userID) { this.userID = userID; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
    public String getDistrict() { return district; }
    public void setDistrict(String district) { this.district = district; }
    public String getTaluka() { return taluka; }
    public void setTaluka(String taluka) { this.taluka = taluka; }
    public String getVillage() { return village; }
    public void setVillage(String village) { this.village = village; }
    public Boolean getActive() { return active; }
    public void setActive(Boolean active) { this.active = active; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}

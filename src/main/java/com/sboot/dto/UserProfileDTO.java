package com.sboot.dto;

import com.sboot.entity.Address;
import com.sboot.entity.User;

public class UserProfileDTO {

    private String userId;
    private String userFullName;
    private String userEmail;
    private String userMobile;
    private String userProfileImg;
    private Address address;

    // Getters and Setters
    public String getUserId() {
        return userId;
    }
    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getUserFullName() {
        return userFullName;
    }
    public void setUserFullName(String userFullName) {
        this.userFullName = userFullName;
    }

    public String getUserEmail() {
        return userEmail;
    }
    public void setUserEmail(String userEmail) {
        this.userEmail = userEmail;
    }

    public String getUserMobile() {
        return userMobile;
    }
    public void setUserMobile(String userMobile) {
        this.userMobile = userMobile;
    }

    public String getUserProfileImg() {
        return userProfileImg;
    }
    public void setUserProfileImg(String userProfileImg) {
        this.userProfileImg = userProfileImg;
    }

    public Address getAddress() {
        return address;
    }
    public void setAddress(Address address) {
        this.address = address;
    }

    // Convert entity to DTO
    public static UserProfileDTO fromEntity(User user) {
        UserProfileDTO dto = new UserProfileDTO();
        dto.setUserId(user.getUserId());
        dto.setUserFullName(user.getUserFullName());
        dto.setUserEmail(user.getUserEmail());
        dto.setUserMobile(user.getUserMobile());
        dto.setUserProfileImg(user.getUserProfileImg());
        dto.setAddress(user.getAddress());
        return dto;
    }
}

package com.abdelwahab.fitnessapp.models.userModels;

import java.util.UUID;

public class User {
    private UUID userID;
    private String userName;
    private String password;
    private String email;
    private String userRole;

    public User() {
    }

    public User(UUID userID, String userName, String password, String email, String userRole) {
        this.userID = userID;
        this.userName = userName;
        this.password = password;
        this.email = email;
        this.userRole = userRole;
    }

    public UUID getUserID() {
        return userID;
    }

    public void setUserID(UUID userID) {
        this.userID = userID;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getUserRole() {
        return userRole;
    }

    public void setUserRole(String userRole) {
        this.userRole = userRole;
    }
}

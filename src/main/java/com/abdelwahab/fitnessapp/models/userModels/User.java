package com.abdelwahab.fitnessapp.models.userModels;

import org.springframework.data.relational.core.mapping.Column;

import java.util.UUID;

public class User {
    @Column("user_id")
    private UUID userID;
    
    @Column("user_name")
    private String userName;
    
    @Column("password")
    private String password;
    
    @Column("email")
    private String email;

    public User() {
    }

    public User(UUID userID, String userName, String password, String email) {
        this.userID = userID;
        this.userName = userName;
        this.password = password;
        this.email = email;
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
}

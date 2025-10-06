package com.jaya.socialmediaapp.bean;

import java.time.LocalDate;

public class User {
    private String userName;
    private String password;
    private String emailId;
    private String phoneNo;
    private LocalDate dateOfBirth;

    public User(String userName_, String password_, String emailId_, String phoneNo_, LocalDate dateOfBirth_){
        this.userName = userName_;
        this.password = password_;
        this.emailId = emailId_;
        this.phoneNo = phoneNo_;
        this.dateOfBirth = dateOfBirth_;
    }

    public User(String userName_, String password_){
        this.userName = userName_;
        this.password = password_;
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

    public String getEmailId() {
        return emailId;
    }


    public String getPhoneNo() {
        return phoneNo;
    }


    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }

}


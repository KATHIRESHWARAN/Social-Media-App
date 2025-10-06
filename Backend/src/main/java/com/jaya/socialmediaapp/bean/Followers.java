package com.jaya.socialmediaapp.bean;


public class Followers {

    private String followerName;
    private String userName;

    public Followers(String followerName_){
        this.followerName = followerName_;
    }

    public Followers(String userName_, String followerName_){
        this.userName = userName_;
        this.followerName = followerName_;
    }

    public String getFollowerName() {
        return followerName;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

   
}

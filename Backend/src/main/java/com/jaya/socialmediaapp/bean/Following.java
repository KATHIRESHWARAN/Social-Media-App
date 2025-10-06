package com.jaya.socialmediaapp.bean;

public class Following {
    private String userName;
    private String followingName;

    public Following(String followingName_){
        this.followingName = followingName_;
    }

    public Following(String userName_, String followingName_){
        this.userName = userName_;
        this.followingName = followingName_;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getFollowingName() {
        return followingName;
    }



   
}


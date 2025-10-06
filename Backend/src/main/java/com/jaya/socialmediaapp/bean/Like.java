package com.jaya.socialmediaapp.bean;

public class Like {
    private int postId;
    private String userName;

    public Like(int postId_,String userName_){
        this.postId = postId_;
        this.userName = userName_;
    }

    public int getPostId() {
        return postId;
    }

    public void setPostId(int postId) {
        this.postId = postId;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

 
}
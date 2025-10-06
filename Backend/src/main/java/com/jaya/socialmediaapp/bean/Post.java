package com.jaya.socialmediaapp.bean;

import java.time.LocalDateTime;

public class Post {
    private int postId;
    private int userId;
    private String userName;
    private String content;
    private LocalDateTime postCreatedAt;
    private int commentCount;
    private int likesCount;

    public Post(String userName_,String content_, LocalDateTime postCreatedAt_){
        this.userName = userName_;
        this.content = content_;
        this.postCreatedAt = postCreatedAt_;
    }

    public Post(int postId_, String userName_, String content_, LocalDateTime postCreatedAt_, int commentCount_, int likesCount_) {
        this.postId = postId_;
        this.userName = userName_;
        this.content = content_;
        this.postCreatedAt = postCreatedAt_;
        this.commentCount = commentCount_;
        this.likesCount = likesCount_;
    }

    public String getContent() {
        return content;
    }


    public int getPostId() {
        return postId;
    }

    public void setPostId(int postId) {
        this.postId = postId;
    }

    public int getUserId() {
        return userId;
    }


    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public LocalDateTime getPostCreatedAt() {
        return postCreatedAt;
    }
    
    public int getCommentCount() {
        return commentCount;
    }


    public int getLikesCount() {
        return likesCount;
    }



}

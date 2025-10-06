package com.jaya.socialmediaapp.bean;

import java.time.LocalDateTime;

public class Comment {
    private int postId;
    private String commenterName;
    private String comment;
    private LocalDateTime commentCreatedAt;

    public Comment(int postId_, String commenterName_, String comment_, LocalDateTime commentCreatedAt_){
        this.postId = postId_;
        this.commenterName = commenterName_;
        this.comment = comment_;
        this.commentCreatedAt = commentCreatedAt_;
    }

    public int getPostId() {
        return postId;
    }

    public void setPostId(int postId) {
        this.postId = postId;
    }

    public String getCommenterName() {
        return commenterName;
    }


    public String getComment() {
        return comment;
    }

    public LocalDateTime getCommentCreatedAt() {
        return commentCreatedAt;
    }

}

package com.jaya.socialmediaapp.services;

import com.jaya.socialmediaapp.bean.Comment;

import java.util.List;

public interface CommentService {
     String createComment(Comment comment);
     List<Comment> showComments(int postId);
}

package com.jaya.socialmediaapp.dao;

import com.jaya.socialmediaapp.bean.Comment;

import java.sql.SQLException;
import java.util.List;

public interface CommentDAO {
    int insertComments(int commenterId, Comment comment) throws SQLException;
    List<Comment> getComments(int postId) throws SQLException;
    void updateCommentCount(int postId) throws SQLException;
    int getCommentCount(int postId) throws SQLException;
}

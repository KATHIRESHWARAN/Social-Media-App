package com.jaya.socialmediaapp.dao;

import com.jaya.socialmediaapp.bean.Post;

import java.sql.SQLException;
import java.util.List;

public interface PostDAO {
    int insertPost(int userId, Post post) throws SQLException;
    List<Post> getPost(String userName) throws SQLException;
    List<Post> getFollowingUserPost(String userName) throws SQLException;
    int checkPostId(int postId) throws SQLException;
    int getUserId(int postId) throws SQLException;
}

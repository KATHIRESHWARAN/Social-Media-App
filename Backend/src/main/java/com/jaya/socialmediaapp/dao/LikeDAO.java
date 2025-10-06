package com.jaya.socialmediaapp.dao;

import com.jaya.socialmediaapp.bean.Like;

import java.sql.SQLException;
import java.util.List;

public interface LikeDAO {
    int insertLikes(Like like) throws SQLException;
    List<Like> getLikes(int postId) throws SQLException;
    String getUserName(int postId)throws SQLException;
    int getLikeCount(int postId) throws SQLException;
    void updateLikeCount(int postId) throws SQLException;
}

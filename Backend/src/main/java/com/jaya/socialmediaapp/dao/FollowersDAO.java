package com.jaya.socialmediaapp.dao;

import com.jaya.socialmediaapp.bean.Followers;

import java.sql.SQLException;
import java.util.List;

public interface FollowersDAO {
    List<Followers> getFollowers(int userId) throws SQLException;
    String getFollowerName(String username,String followerName) throws SQLException;

}

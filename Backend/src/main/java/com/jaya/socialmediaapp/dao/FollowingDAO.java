package com.jaya.socialmediaapp.dao;

import com.jaya.socialmediaapp.bean.Following;

import java.sql.SQLException;
import java.util.ArrayList;

public interface FollowingDAO {
    ArrayList<Following> getFollowing(int userId) throws SQLException;
    int insertFollowing(Following following) throws SQLException;
    String getFollowingName(Following followingName) throws SQLException;
}

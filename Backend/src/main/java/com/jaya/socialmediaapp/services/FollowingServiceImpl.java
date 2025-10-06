package com.jaya.socialmediaapp.services;

import com.jaya.socialmediaapp.bean.Following;
import com.jaya.socialmediaapp.dao.FollowingDAOImpl;
import com.jaya.socialmediaapp.dao.UserDAOImpl;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class FollowingServiceImpl implements FollowingService{
    FollowingDAOImpl followingDAO = new FollowingDAOImpl();
    UserDAOImpl userDAO = new UserDAOImpl();

    @Override
    public String addFollowing(Following following){

        try {
            if(followingDAO.getFollowingName(following) != null){
                return "Following Already Exists.";
            }

            if(followingDAO.insertFollowing(following) != 0){
                return "Following Added";
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return null;
    }

    @Override
    public List<Following> getFollowing(String userName){
        List<Following> followingList = new ArrayList<>();

        try {
            int userId = userDAO.getUserId(userName);
            followingList = followingDAO.getFollowing(userId);
        }
        catch (SQLException e) {
            e.getMessage();
        }

        return followingList;
    }
}

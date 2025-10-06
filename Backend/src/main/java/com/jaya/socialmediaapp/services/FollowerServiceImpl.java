
package com.jaya.socialmediaapp.services;

import com.jaya.socialmediaapp.bean.Followers;
import com.jaya.socialmediaapp.dao.FollowersDAOImpl;
import com.jaya.socialmediaapp.dao.UserDAOImpl;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class FollowerServiceImpl implements FollowerService {

    FollowersDAOImpl followersDAO = new FollowersDAOImpl();
    UserDAOImpl userDAO = new UserDAOImpl();

    @Override
    public List<Followers> getFollowers(String userName) {
        List<Followers> followersList = new ArrayList<>();

        try {
            int userId = userDAO.getUserId(userName);
            followersList = followersDAO.getFollowers(userId);
        }
        catch (SQLException e) {
            e.getMessage();
        }

        return followersList;
    }
}

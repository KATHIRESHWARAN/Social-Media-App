/**
 *
 *      Followers DAO
 *
 *      1. getFollowers() - get Followers list for given users  from the database
 *      2. getFollowerName() - get followers Name from the database
 */

package com.jaya.socialmediaapp.dao;

import com.jaya.socialmediaapp.bean.Followers;
import com.jaya.socialmediaapp.support.CreatedConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class FollowersDAOImpl implements FollowersDAO{

    private final Connection con = CreatedConnection.getConnection();
    UserDAOImpl userDAO = new UserDAOImpl();

    @Override
    public List<Followers> getFollowers(int userId) throws SQLException {
        List<Followers> followersList = new ArrayList<>();
           String query = "SELECT user_id FROM following WHERE following_id = ?";
           PreparedStatement preparedStatement = con.prepareStatement(query);
           preparedStatement.setInt(1,userId);
           ResultSet resultSet = preparedStatement.executeQuery();

           while (resultSet.next()){
               String followerName = userDAO.getUserName(resultSet.getInt(1));
               if(followerName != null){
                   followersList.add(new Followers(followerName));
               }
           }

        return followersList;
    }

    @Override
    public String getFollowerName(String userName, String followerName) throws SQLException {
        String query = " SELECT follower_id FROM followers WHERE user_id = ? ";
        PreparedStatement preparedStatement = con.prepareStatement(query);
        int userId = userDAO.getUserId(userName);
        preparedStatement.setInt(1, userId);
        ResultSet resultSet = preparedStatement.executeQuery();

        while (resultSet.next()){
            int id = resultSet.getInt(1);
            if(id != 0){
                return userDAO.getUserName(id);
            }
        }

        return null;
    }
}

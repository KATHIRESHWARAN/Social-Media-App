/**
 *
 *      Following DAO
 *
 *      1. getFollowing() - get Following list for given users from the database
 *      2. insertFollowing() - insert following into the database
 *      3. getFollowingName() - get following Name from the database
 */

package com.jaya.socialmediaapp.dao;

import com.jaya.socialmediaapp.bean.Following;
import com.jaya.socialmediaapp.support.CreatedConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class FollowingDAOImpl implements FollowingDAO{
    private final Connection con = CreatedConnection.getConnection();
    UserDAOImpl userDAO = new UserDAOImpl();

    @Override
    public ArrayList<Following> getFollowing(int userId) throws SQLException {
        ArrayList<Following> followersList = new ArrayList<>();
            String query = "SELECT following_id FROM following WHERE user_id = ?";
            PreparedStatement preparedStatement = con.prepareStatement(query);
            preparedStatement.setInt(1,userId);
            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()){
                String followingName = userDAO.getUserName(resultSet.getInt(1));
                if(followingName != null){
                    followersList.add(new Following(followingName));
                }
            }

        return followersList;
    }

    @Override
    public int insertFollowing(Following following) throws SQLException {
        String query = "INSERT INTO following (user_id,following_id) VALUES (?,?)";
        PreparedStatement preparedStatement = con.prepareStatement(query);
        int userId = userDAO.getUserId(following.getUserName());
        int followingId = userDAO.getUserId(following.getFollowingName());
        preparedStatement.setInt(1,userId);
        preparedStatement.setInt(2, followingId);
        return preparedStatement.executeUpdate();
    }

    @Override
    public String getFollowingName(Following following) throws SQLException {
        String query = " SELECT user_id,following_id FROM following WHERE user_id = ? ";
        PreparedStatement preparedStatement = con.prepareStatement(query);
        int followingId = userDAO.getUserId(following.getUserName());
        preparedStatement.setInt(1, followingId);
        ResultSet resultSet = preparedStatement.executeQuery();
        String result = null;
        while (resultSet.next()){
            String userName = userDAO.getUserName(resultSet.getInt(1));
            String followingName = userDAO.getUserName(resultSet.getInt(2));

            if(following.getUserName().equals(userName) && following.getFollowingName().equals(followingName)){
                return userName;
            }
        }

        return result;
    }
}

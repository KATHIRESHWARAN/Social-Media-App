/**
 *
 *      User DAO
 *
 *      1. insetUserInfo() - insert user details into the database
 *      2. getUserName() - get Username in given user id from the database
 *      3. getPassword() - get password in given user id from the database
 *      4. getUserId() - get user id in given username from the database
 */


package com.jaya.socialmediaapp.dao;

import com.jaya.socialmediaapp.bean.User;
import com.jaya.socialmediaapp.support.CreatedConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UserDAOImpl implements UserDAO{
    private final Connection con = CreatedConnection.getConnection();

    @Override
    public int insertUserInfo(User user) throws SQLException {
        String query = "INSERT INTO users (username,password,email,phoneno,birthdate) VALUES (?,?,?,?,?)";
        PreparedStatement preparedStatement = con.prepareStatement(query);
        preparedStatement.setString(1,user.getUserName());
        preparedStatement.setString(2,user.getPassword());
        preparedStatement.setString(3,user.getEmailId());
        preparedStatement.setString(4,user.getPhoneNo());
        java.sql.Date sqlBirthDate = java.sql.Date.valueOf(user.getDateOfBirth());
        preparedStatement.setDate(5,  sqlBirthDate);
        return preparedStatement.executeUpdate();
    }

    @Override
    public String getUserName(int userId) throws SQLException {
        String query = "SELECT username FROM users WHERE user_id = ?";
        PreparedStatement preparedStatement = con.prepareStatement(query);
        preparedStatement.setInt(1,userId);
        ResultSet resultSet = preparedStatement.executeQuery();
        String result = null;
        while (resultSet.next()){
            result = resultSet.getString("username");
        }
        return result;
    }

    @Override
    public String getPassword(int userid) throws SQLException{
        String query = "SELECT password FROM users WHERE user_id = ?";
        PreparedStatement preparedStatement = con.prepareStatement(query);
        preparedStatement.setInt(1,userid);
        ResultSet resultSet = preparedStatement.executeQuery();
        String result = null;
        while (resultSet.next()){
            result = resultSet.getString("password");
        }
        return result;
    }

    @Override
    public int getUserId(String userName) throws SQLException {
  
        String query = "SELECT user_id FROM users WHERE username = ?";
        PreparedStatement preparedStatement = con.prepareStatement(query);
        preparedStatement.setString(1,userName);
        ResultSet resultSet = preparedStatement.executeQuery();
        int result = 0;
        while (resultSet.next()){
            result = resultSet.getInt("user_id");
        }
        return result;
    }

}

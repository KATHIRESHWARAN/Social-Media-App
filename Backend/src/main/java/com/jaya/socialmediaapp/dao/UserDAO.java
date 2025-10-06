package com.jaya.socialmediaapp.dao;

import com.jaya.socialmediaapp.bean.User;

import java.sql.SQLException;

public interface UserDAO {
    int insertUserInfo(User user) throws SQLException;
    String getUserName(int userId) throws SQLException;
    String getPassword(int userid) throws SQLException;
    int getUserId(String userName) throws SQLException;

}

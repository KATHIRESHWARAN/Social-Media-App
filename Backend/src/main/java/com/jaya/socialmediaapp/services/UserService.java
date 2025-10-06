package com.jaya.socialmediaapp.services;

import com.jaya.socialmediaapp.bean.User;

public interface UserService {
    String hashPassword(String password);
    boolean passwordValidation(String password);
    boolean phoneNumberValidation(String phoneNumber);
    boolean emailValidation(String email);
    String validateUserDetails(User user);
    String createUsers(User user);
    String loginAuthentication(User user);
    String getUserName(int userId);
    boolean checkUserName(String userName);
    String getPassword(int userId);
}

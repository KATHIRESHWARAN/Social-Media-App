package com.jaya.socialmediaapp.services;

import com.jaya.socialmediaapp.bean.User;
import com.jaya.socialmediaapp.dao.UserDAOImpl;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.sql.SQLException;
import java.util.Base64;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class UserServiceImpl implements UserService{

    UserDAOImpl userDAO = new UserDAOImpl();

    @Override
    public String hashPassword(String password) {
        try{
            MessageDigest digest = MessageDigest.getInstance("SHA-512");

            byte[] hashedBytes =digest.digest(password.getBytes());

            return Base64.getEncoder().encodeToString(hashedBytes);

        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }

    }


    @Override
    public boolean passwordValidation(String password){
        if (password == null || password.isEmpty()) {
            return false; // Return false if the phone number is null or empty
        }
        String passwordPattern = "^(?=.*[A-Z])(?=.*[a-z])(?=.*\\d)(?=.*[!@#$%^&*(),.?:{}|<>])[A-Za-z\\d!@#$%^&*(),.?:{}|<>]{15,}$";

        Pattern pattern = Pattern.compile(passwordPattern);
        Matcher matcher = pattern.matcher(password);

        if(matcher.matches()){
            return true;
        }

        return false;
    }

    @Override
    public boolean phoneNumberValidation(String phoneNumber){
        if (phoneNumber == null || phoneNumber.isEmpty()) {
            return false; // Return false if the phone number is null or empty
        }

        String phoneNumberPattern = "^[6-9]\\d{9}$";

        Pattern pattern = Pattern.compile(phoneNumberPattern);
        Matcher matcher = pattern.matcher(phoneNumber);

        return matcher.matches();
    }

    @Override
    public boolean emailValidation(String email){

        if (email == null || email.isEmpty()) {
            return false; // Return false if the phone number is null or empty
        }
        String emailPattern = "^[a-zA-Z0-9]+@gmail\\.com$";

        Pattern pattern = Pattern.compile(emailPattern);
        Matcher matcher = pattern.matcher(email);

        return matcher.matches();
    }

    @Override
    public String validateUserDetails(User user) {
        if (!passwordValidation(user.getPassword())) {
            return "Invalid password. The password must meet the following conditions: \n" +
                    "- At least 15 characters long. \n" +
                    "- Contains both lowercase and uppercase letters. \n" +
                    "- Contains numbers only (no special characters).";
        }
        if (!emailValidation(user.getEmailId())) {
            return "Invalid Email ID. The Email ID must meet the following conditions: \n" +
                    "- email end with @gmail.com";
        }
        if (!phoneNumberValidation(user.getPhoneNo())) {
            return "Invalid Phone Number.";
        }
        return null;
    }

    @Override
    public String createUsers(User user){
        try{

            if (user.getUserName() == null || user.getUserName().isEmpty()) {
                 return "Username cannot be empty.";
            }
            // Check if username already exists
            if (userDAO.getUserId(user.getUserName()) != 0) {
                return "User Name already exists.";
            }

            // Validate password, email, and phone number
            String validationMessage = validateUserDetails(user);
            if (validationMessage != null) {
                return validationMessage;
            }

            // Hash the password
            String hashedPassword = hashPassword(user.getPassword());
            user.setPassword(hashedPassword);

            // Insert user info into the database
            int result = userDAO.insertUserInfo(user);
            if (result != 0){
                return "Account Created Successfully";
            }

        }
        catch (SQLException e) {
            return e.getMessage();
        }

        return "Account is not Created.";
    }

    @Override
    public String loginAuthentication(User user){
        try{
            int userId = userDAO.getUserId(user.getUserName());
            if(userId != 0) {
                String storedPassword = getPassword(userId);
                if(storedPassword != null){
                    String hashedPassword = hashPassword(user.getPassword());
                    if (storedPassword.equals(hashedPassword)) {
                        return "Login Successfully";
                    }
                }
            }
        }
        catch (SQLException e){
            return e.getMessage();
        }
        return "Invalid Username or Password.";
    }


    @Override
    public String getUserName(int userId){
        try{
            String userName = userDAO.getUserName(userId);
            if(userName != null){
                return userName;
            }
        }
        catch (SQLException e){
            return e.getMessage();
        }
        return null;
    }

    @Override
    public boolean checkUserName(String userName){
        try{
            int userId = userDAO.getUserId(userName);
            if(userId != 0){
                return true;
            }
        }
        catch (SQLException e) {
            e.getMessage();
        }

        return false;
    }

    @Override
    public String getPassword(int userId){
        try{
            String password = userDAO.getPassword(userId);
            if(password != null){
                return password;
            }
        }
        catch (SQLException e){
            return e.getMessage();
        }
        return null;
    }
}

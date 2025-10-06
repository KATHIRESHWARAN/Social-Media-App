package com.jaya.socialmediaapp.controller;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.json.JSONException;
import org.json.JSONObject;

import com.jaya.socialmediaapp.bean.User;
import com.jaya.socialmediaapp.services.UserServiceImpl;

@WebServlet("/createAccount")
public class CreateAccountServlet extends HttpServlet{
	
	private static final long serialVersionUID = 1L;
	
	UserServiceImpl userService = new UserServiceImpl();
	
	public void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		
		
		BufferedReader reader = new BufferedReader(new InputStreamReader(req.getInputStream()));
		StringBuilder jsonString = new StringBuilder();
		String line;
		while ((line = reader.readLine()) != null) {
		    jsonString.append(line);
		}
		
		
		try {
		    if (jsonString.toString().startsWith("{")) {
		        JSONObject jsonObject = new JSONObject(jsonString.toString());
		        
		          String userName = jsonObject.getString("userName");
				  String password = jsonObject.getString("password");
				  String emailId = jsonObject.getString("emailId");
				  String phoneNo = jsonObject.getString("phoneNo");
				  String date = jsonObject.getString("date");
				  
				  DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
				  
				  LocalDate dateOfBirth = LocalDate.parse(date,formatter);
				
				  User user = new User(userName, password, emailId, phoneNo, dateOfBirth);
				  String result = userService.createUsers(user);
		        JSONObject responseJson = new JSONObject();
		        responseJson.put("message", result);

		        res.setContentType("application/json");
		        res.setCharacterEncoding("UTF-8");
		        PrintWriter out = res.getWriter();
		        out.println(responseJson.toString());
		        out.flush();	
		        
		    } else {
		        // Handle case where the request body isn't valid JSON
		        res.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid JSON format.");
		    }
		} catch (JSONException e) {
		    // If an error occurs during parsing, send a 400 error with the message
		    res.sendError(HttpServletResponse.SC_BAD_REQUEST, "Malformed JSON: " + e.getMessage());
		}

	}

}

package com.jaya.socialmediaapp.controller;

import java.io.BufferedReader;
import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


import org.json.JSONObject;

import com.google.gson.Gson;
import com.jaya.socialmediaapp.services.UserServiceImpl;


@WebServlet("/searchUser")
public class SearchUserServlet extends HttpServlet{

	private static final long serialVersionUID = 1L;
	
	UserServiceImpl userService = new UserServiceImpl();

	public void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException{
		res.setContentType("application/json");
        res.setCharacterEncoding("UTF-8");

        StringBuilder stringBuilder = new StringBuilder();
        BufferedReader reader = req.getReader();
        String line;
        while ((line = reader.readLine()) != null) {
            stringBuilder.append(line);
        }

        // Parse the JSON into a Java object (in this case, a Map)
        JSONObject jsonObject = new JSONObject(stringBuilder.toString());
        
        String userName = jsonObject.getString("userName");
		
		if(userService.checkUserName(userName)){
			
			String jsonResponse = new Gson().toJson(userName);
            res.getWriter().write(jsonResponse);
			
		}
		
	}

}

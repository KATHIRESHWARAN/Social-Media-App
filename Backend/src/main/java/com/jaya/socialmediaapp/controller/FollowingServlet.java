package com.jaya.socialmediaapp.controller;

import java.io.BufferedReader;
import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.json.JSONObject;

import com.google.gson.Gson;
import com.jaya.socialmediaapp.bean.Following;
import com.jaya.socialmediaapp.services.FollowingServiceImpl;


@WebServlet("/following")
public class FollowingServlet extends HttpServlet{
	
	
	private static final long serialVersionUID = 1L;
	
	FollowingServiceImpl followingService = new FollowingServiceImpl();
	
	
	public void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		res.setContentType("application/json");
        res.setCharacterEncoding("UTF-8");

        Gson gson = new Gson();
        
        StringBuilder stringBuilder = new StringBuilder();
        BufferedReader reader = req.getReader();
        String line;
        while ((line = reader.readLine()) != null) {
            stringBuilder.append(line);
        }
		
        JSONObject jsonObject = new JSONObject(stringBuilder.toString());
        
        String loginUserName = jsonObject.getString("loginUserName");
        
		String searchUserName = jsonObject.getString("searchUserName");
		
		
		String result = followingService.addFollowing(new Following(loginUserName,searchUserName));
		String jsonResponse = gson.toJson(result);
        res.getWriter().write(jsonResponse);
		
	}
	
	
	protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        
		res.setContentType("application/json");
        res.setCharacterEncoding("UTF-8");
		
		String userName = req.getParameter("userName");

        if (userName != null && !userName.isEmpty()) {
            // Get the list of following using the service
            List<Following> followingList = followingService.getFollowing(userName); // Assuming `getFollowing` is implemented similarly

            Gson gson = new Gson();
            String jsonResponse = gson.toJson(followingList);

            res.getWriter().write(jsonResponse);
        }
        else{
        	res.setStatus(HttpServletResponse.SC_BAD_REQUEST);
        }

    }

}

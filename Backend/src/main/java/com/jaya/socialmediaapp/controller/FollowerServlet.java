package com.jaya.socialmediaapp.controller;

import java.util.*;
import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.google.gson.Gson;
import com.jaya.socialmediaapp.bean.Followers;
import com.jaya.socialmediaapp.services.FollowerServiceImpl;


@WebServlet("/followers")
public class FollowerServlet extends HttpServlet{
	
	
	private static final long serialVersionUID = 1L;
	
	FollowerServiceImpl followerService = new FollowerServiceImpl();
	
	protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		res.setContentType("application/json");
        res.setCharacterEncoding("UTF-8");
		
		String userName = req.getParameter("userName");

        if (userName != null && !userName.isEmpty()) {
        	
            List<Followers> followersList = followerService.getFollowers(userName);

            Gson gson = new Gson();
            String jsonResponse = gson.toJson(followersList);

            res.getWriter().write(jsonResponse);
        }
        else{
        	res.setStatus(HttpServletResponse.SC_BAD_REQUEST);
        }
    }

}

package com.jaya.socialmediaapp.controller;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.time.LocalDateTime;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.json.JSONObject;

import com.google.gson.Gson;
import com.jaya.socialmediaapp.bean.Post;
import com.jaya.socialmediaapp.services.PostServiceImpl;

@WebServlet("/post")
public class PostServlet extends HttpServlet{
	
	private static final long serialVersionUID = 1L;
	
	PostServiceImpl postService = new PostServiceImpl();
	
	
	public void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException{
		
		res.setContentType("application/json");
        res.setCharacterEncoding("UTF-8");
        
        Gson gson = new Gson(); 

        BufferedReader reader = new BufferedReader(new InputStreamReader(req.getInputStream()));
		StringBuilder jsonString = new StringBuilder();
		String line;
		while ((line = reader.readLine()) != null) {
		    jsonString.append(line);
		}
		
            
            
            JSONObject jsonObject = new JSONObject(jsonString.toString());
            
            String userName = jsonObject.getString("userName");
            
            String content = jsonObject.getString("content");
            
            LocalDateTime postCreatedAt = LocalDateTime.now(); // Get the current date and time
            
            // Create a Post object
            Post post = new Post(userName, content, postCreatedAt);
            
            String result = postService.createPost(post);
  
            String jsonResponse = gson.toJson(result);
	        res.getWriter().write(jsonResponse);
	}

	public void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException, ServletException{
		
		String action = req.getParameter("userRole");
		
		
		res.setContentType("application/json");
        res.setCharacterEncoding("UTF-8");
		
		if("user".equals(action)){
			
			String userName = req.getParameter("userName");

	        List<Post> postList = postService.showPost(userName);
	      
	        Gson gson = new Gson();
            String jsonResponse = gson.toJson(postList);
            
            res.getWriter().write(jsonResponse);
		}
		else if("otherUser".equals(action)){
			
			String userName = req.getParameter("userName");

	        List<Post> postList = postService.showPost(userName);
	      
	        Gson gson = new Gson();
            String jsonResponse = gson.toJson(postList);

            
            res.getWriter().write(jsonResponse);
		}
		else if("followingUser".equals(action)){
			String userName = req.getParameter("userName");
			
	        List<Post> postList = postService.getFollowingUserPost(userName);
	        
	        Gson gson = new Gson();
            String jsonResponse = gson.toJson(postList);
            
            res.getWriter().write(jsonResponse);
		}
	}
	
	

}

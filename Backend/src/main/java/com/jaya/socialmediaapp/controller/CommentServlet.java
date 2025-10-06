package com.jaya.socialmediaapp.controller;

import java.io.BufferedReader;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.json.JSONObject;

import com.google.gson.Gson;
import com.jaya.socialmediaapp.bean.Comment;
import com.jaya.socialmediaapp.services.CommentServiceImpl;
import com.jaya.socialmediaapp.services.PostServiceImpl;


@WebServlet("/comment")
public class CommentServlet extends HttpServlet{
	

	private static final long serialVersionUID = 1L;
	
	CommentServiceImpl commentService = new CommentServiceImpl();
	PostServiceImpl postService = new PostServiceImpl();
	
	
	public void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException{
		res.setContentType("application/json");
        res.setCharacterEncoding("UTF-8");

        Gson gson = new Gson();
        // Read the JSON data from the request body
        StringBuilder stringBuilder = new StringBuilder();
        BufferedReader reader = req.getReader();
        String line;
        while ((line = reader.readLine()) != null) {
            stringBuilder.append(line);
        }
		
        JSONObject jsonObject = new JSONObject(stringBuilder.toString());
        
        String loginUserName = jsonObject.getString("loginUserName");
        
		String searchUserName = jsonObject.getString("searchUserName");
		
		int postId = Integer.parseInt(jsonObject.getString("postId")); // Post ID
        String comment = jsonObject.getString("comment");
		
		if(postService.checkPostId(postId, searchUserName)){
			LocalDateTime commentsCreatedAt = LocalDateTime.now();
			String result = commentService.createComment(new Comment(postId, loginUserName, comment, commentsCreatedAt));
			String jsonResponse = gson.toJson(result);
	        res.getWriter().write(jsonResponse);
		}
		else{
			String jsonResponse = gson.toJson("Invalid Post ID");
	        res.getWriter().write(jsonResponse);
		}
		
	}
	
	
	
	
	public void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException, ServletException{
		
		res.setContentType("application/json");
        res.setCharacterEncoding("UTF-8");
		
		int postId = Integer.parseInt(req.getParameter("postId"));	
		String userName = req.getParameter("userName");

        if(postService.checkPostId(postId, userName)){
        	
        	List<Comment> commentList = commentService.showComments(postId);
        	
        	Gson gson = new Gson();
            String jsonResponse = gson.toJson(commentList);

            
            res.getWriter().write(jsonResponse);
        	
        }
        else{
        	res.setStatus(HttpServletResponse.SC_BAD_REQUEST);
        }
		
	}
	
}

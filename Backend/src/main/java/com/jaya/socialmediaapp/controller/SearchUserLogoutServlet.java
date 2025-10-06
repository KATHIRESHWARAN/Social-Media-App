package com.jaya.socialmediaapp.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/searchlogout")
public class SearchUserLogoutServlet {
	public void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException{
			
			HttpSession session = req.getSession(false);
			
			if(session != null){
				session.invalidate();
			}
			
			req.getRequestDispatcher("/userheader.jsp").forward(req, res);
		}
}

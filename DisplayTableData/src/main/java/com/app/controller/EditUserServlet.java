package com.app.controller;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.app.model.User;
import com.app.model.UserDAO;

@WebServlet("/EditUser")
public class EditUserServlet extends HttpServlet{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
		//stores the user id 
		Long id = Long.parseLong(request.getParameter("id"));
		//create object for UserDAO class
		UserDAO userDAO = new UserDAO();
		//call getUserById method
		User user = userDAO.getUserById(id);
		//set user in request scope
		request.setAttribute("user", user);
		//create request dispatcher and forward request and response to edit-user.jsp
		RequestDispatcher rd = request.getRequestDispatcher("edit-user.jsp");
		rd.forward(request, response);
		
		
		
	}

}















package com.app.controller;

import java.io.IOException;
import java.util.ArrayList;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.app.model.User;
import com.app.model.UserDAO;

@WebServlet("/users")
public class GetUserServlet extends HttpServlet{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
		UserDAO userDAO = new UserDAO();
		ArrayList<User> userList = userDAO.getAllUsers();
		request.setAttribute("users", userList);
		request.getRequestDispatcher("/users.jsp").forward(request, response);
	}

}

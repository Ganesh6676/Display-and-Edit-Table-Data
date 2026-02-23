package com.app.controller;

import java.io.IOException;


import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.app.model.User;
import com.app.model.UserDAO;


@WebServlet("/UpdateUser")
public class UpdateUserServlet extends HttpServlet{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
		//load the updated data from request
		Long id = Long.parseLong(request.getParameter("id"));
		String name = request.getParameter("name");
		String email = request.getParameter("email");
		String phone = request.getParameter("phone");
		String city = request.getParameter("city");
		
		//create a new user object using the above details
		User user = new User(id, name, email, phone, city);
		
		//call updateUser method from UserDAO to update details
		UserDAO userDAO = new UserDAO();
		boolean result = userDAO.updateUser(user);
		
		
		if(result) {
			HttpSession hs = request.getSession();
			hs.setAttribute("msg", "The User Details Updated.");
			response.sendRedirect("users");
		}else {
			HttpSession hs = request.getSession();
			hs.setAttribute("msg", "The User Details Updation is failed.");
			response.sendRedirect("users");
		}
		
		
	}

}




























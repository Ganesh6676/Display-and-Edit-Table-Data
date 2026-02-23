package com.app.model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import com.app.dbcon.DBConnection;

public class UserDAO {

	public ArrayList<User> getAllUsers(){
		ArrayList<User> userList = new ArrayList<User>();
		Connection con = DBConnection.getConnection();
		String query = "select * from user_details";
		try {
			PreparedStatement ps = con.prepareStatement(query);
			ResultSet rs = ps.executeQuery();
			while(rs.next()) {
				Long id = rs.getLong("ID");
				String name = rs.getString("NAME");
				String email = rs.getString("EMAIL");
				String phone = rs.getString("PHONE");
				String city = rs.getString("CITY");
				
				User user = new User(id,name,email,phone,city);
				userList.add(user);
			}

			rs.close();
			con.close();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}


		return userList;
	}//end of method
	
	
	//return user by id 
	public User getUserById(Long id) {
		User user = null;
		//get connection object 
		Connection con = DBConnection.getConnection();
		//query to select user details by id 
		String query = "select * from user_details where id = ?";
		try {
			PreparedStatement ps = con.prepareStatement(query);
			ps.setLong(1, id);
			ResultSet rs = ps.executeQuery();
			
			if(rs.next()) {
				Long userId = rs.getLong(1);
				String name = rs.getString(2);
				String email = rs.getString(3);
				String phone = rs.getString(4);
				String city = rs.getString(5);
				user = new User(userId, name, email,phone,city);
			}
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return user;	
	}//end of method
	
	//method returns the status of user updation process
	public boolean updateUser(User user) {
		boolean result = false;
		//getting db connection
		Connection con = DBConnection.getConnection();
		//update query
		String query = "update user_details set name=?,email=?,phone=?,city=? where id =?";
		try {
			//prepared statemnt with query
			PreparedStatement ps = con.prepareStatement(query);
			//setting values to ps
			ps.setString(1, user.getName());
			ps.setString(2, user.getEmail());
			ps.setString(3, user.getPhone());
			ps.setString(4, user.getCity());
			ps.setLong(5, user.getId());
			//calling method to run query in db
			int update = ps.executeUpdate();
			//updating result value based on update status
			if(update>0) result = true;
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return result;
	}//end of method
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}

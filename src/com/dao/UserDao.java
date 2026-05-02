package com.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import com.entity.User;
import com.util.JDBCUtil;

public class UserDao {
	
	//project 2- User Management System
	//user-username, password, email, gender, mobileNo, Address
	//userDao-saveUser, UpdateUser, deleteUserById, deleteAll, getUserByUsername, getAllUser
	//userService
	//userController
	//userMain
	//AppException
	
	
	Connection con=JDBCUtil.jdbcConnection();
	
	public String saveUser(User user)
	{
		try
		{
			PreparedStatement pst=con.prepareStatement("insert into users values(?,?,?,?,?,?)");
			
			pst.setString(1,user.getUsername());
			pst.setString(2,user.getPassword());
			pst.setString(3,user.getEmail());
			pst.setString(4,user.getGender());
			pst.setString(5,user.getMobileNo());
			pst.setString(6,user.getAddress());
			
			pst.execute();
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		
		return "Save User Successfully";
	}
	
	public String updateUser(User user)
	{
		try
		{
			PreparedStatement pst=con.prepareStatement("update users set  password=?, email=?, gender=?, mobileNo=?, address=? where username=? ");
			
			
			pst.setString(1, user.getPassword());
			pst.setString(2,user.getEmail());
			pst.setString(3, user.getGender());
			pst.setString(4, user.getMobileNo());
			pst.setString(5, user.getAddress());
			pst.setString(6,user.getUsername());
			
			pst.execute();
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		
		return "Update User SuccessFully";
		
	}
	
	public String deleteUserByUsername(String username)
	{
		try
		{
			PreparedStatement pst=con.prepareStatement("delete from users where username=?");
			pst.setString(1,username);
			
			//1=if user will delete
			//0=if user will not delete
			int value=pst.executeUpdate();
			if(value>0)
			{
				return "User deleted Successfully";
			}
			else
			{
				return null;
			}
		}
		catch(Exception e)
		{
			e.printStackTrace();
			return "Error deleting user";
		}
		
	}
	
	public String deleteAll()
	{
		try
		{
			PreparedStatement pst=con.prepareStatement("truncate table users");
			pst.execute();
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		
		return "All Users Deleted Successfully";
		
	}
	
	public User getUserByUsername(String username)
	{
		User user=null;
		try
		{
			PreparedStatement pst=con.prepareStatement("select * from users where username=?");
			
			pst.setString(1, username);
			ResultSet rs=pst.executeQuery();
			
			while(rs.next())
			{
				String username1=rs.getString("username");
				String password=rs.getString("password");
				String email=rs.getString("email");
				String gender=rs.getString("gender");
				String mobileNo=rs.getString("mobileNo");
				String address=rs.getString("address");
				
				user=new User(username1,password,email,gender,mobileNo,address);
			}
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		return user;
	}
	
	public ArrayList<User> getAllUsers()
	{
		ArrayList<User> users=new ArrayList<User>();
		User user=null;
		try
		{
			PreparedStatement pst=con.prepareStatement("select * from users");
			
			ResultSet rs=pst.executeQuery();
			
			while(rs.next())
			{
				String username=rs.getString("username");
				String password=rs.getString("password");
				String email=rs.getString("email");
				String gender=rs.getString("gender");
				String mobileNo=rs.getString("mobileNo");
				String address=rs.getString("address");
				
				user=new User(username,password,email,gender,mobileNo,address);
				users.add(user);
			}
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		
		return users;
	}
}

package com.controller;

import java.util.ArrayList;

import com.entity.User;
import com.service.UserService;

public class UserController {

	UserService service=new UserService();
	
	public String saveUser(User user)
	{
		String msg=service.saveUser(user);
		return msg;
	}
	
	public String updateUser(User user)
	{
		String msg=service.updateUser(user);
	    return msg;
	}
	
	public String deleteUserByUsername(String username)
	{
		String msg=service.deleteUserByUsername(username);
		return msg;
	}
	
	public String deleteAllUsers()
	{
		String msg=service.deleteAllUsers();
		return msg;
	}
	
	public User getUserByUsername(String username)
	{
		User user=service.getUserByUsername(username);
		return user;
	}
	
	public ArrayList<User> getAllUsers()
	{
		ArrayList<User> users=service.getAllUsers();
		return users;
	}
	
	public ArrayList getFemaleUsers()
	{
		ArrayList<User> femaleUsers=service.getAllFemaleUsers();
		return femaleUsers;
	}
	
	public ArrayList<User> getMaleUsers()
	{
		ArrayList<User> maleUsers=service.getAllMaleUsers();
		return maleUsers;
	}
}

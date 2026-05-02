package com.service;

import java.util.ArrayList;

import com.dao.UserDao;
import com.entity.User;

public class UserService {
	
	UserDao dao=new UserDao();
	
	public String saveUser(User user)
	{
		String msg=dao.saveUser(user);
		return msg;
	}
	
	public String updateUser(User user)
	{
		String msg=dao.updateUser(user);
		return msg;
	}
	
	public String deleteUserByUsername(String username)
	{
		String msg=dao.deleteUserByUsername(username);
		return msg;
	}
	
	public String deleteAllUsers()
	{
		String msg=dao.deleteAll();
		return msg;
	}
	
	public User getUserByUsername(String username)
	{
		User user=dao.getUserByUsername(username);
		return user;
	}
	
	public ArrayList<User> getAllUsers()
	{
		ArrayList<User> users=dao.getAllUsers();
		return users;
	}
	
	public ArrayList<User> getAllFemaleUsers()
	{
		ArrayList<User> users=dao.getAllUsers();
		ArrayList<User> femaleUsers=new ArrayList<User>();
		
		for(User u:users){
			{
				if(u.getGender().equals("Female"))
				{
					femaleUsers.add(u);
				}
			}
			
		}
		
		return femaleUsers;
	}
	
	public ArrayList<User> getAllMaleUsers()
	{
		ArrayList<User> users=dao.getAllUsers();
		ArrayList<User> maleUsers=new ArrayList<User>();
		
		
		for(User u:users)
		{
			if(u.getGender().equals("Male"))
			{
				maleUsers.add(u);
			}
		}
		
		return maleUsers;
	}

}

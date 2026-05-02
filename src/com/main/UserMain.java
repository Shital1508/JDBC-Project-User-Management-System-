package com.main;

import java.util.ArrayList;
import java.util.Scanner;

import com.controller.UserController;
import com.entity.User;

public class UserMain {

	public static void main(String[] args) {
		
		UserController controller=new UserController();
		
		while(true)
		{                                                           
			Scanner sc=new Scanner(System.in);
			
			
			System.out.println("1.Save user");
			System.out.println("2.Update user");
			System.out.println("3.Delete User By Username");
			System.out.println("4.Delete All Users");
			System.out.println("5.Get User By Username");
			System.out.println("6.Get All Users");
			System.out.println("7.Get only Female Users");
			System.out.println("8.Get only Male Users");
			
			System.out.println("9.Exist");
			
			
			System.out.println("Enter your choice");
			int choice=sc.nextInt();
			sc.nextLine();
		    	
			if(choice==1)
			{
				System.out.println("Enter Username : ");
				String username=sc.nextLine();
				System.out.println("Enter Password : ");
				String password=sc.nextLine();
				System.out.println("Enter Email : ");
				String email=sc.nextLine();
				System.out.println("Enter Gender : ");
				String gender=sc.nextLine();
				System.out.println("Enter Mobile No : ");
				String mobileNo=sc.nextLine();
				System.out.println("Enter Address : ");
				String address=sc.nextLine();
				
				User user=new User();
				
				user.setUsername(username);
				user.setPassword(password);
				user.setEmail(email);
				user.setGender(gender);
				user.setMobileNo(mobileNo);
				user.setAddress(address);
				
				String msg=controller.saveUser(user);
				System.out.println(msg);
		    }
			
			else if(choice==2)
			{
				System.out.println("Enter Username : ");
				String username=sc.nextLine();
				System.out.println("Enter Password : ");
				String password=sc.nextLine();
				System.out.println("Enter Email : ");
				String email=sc.nextLine();
				System.out.println("Enter Gender : ");
				String gender=sc.nextLine();
				System.out.println("Enter Mobile No : ");
				String mobileNo=sc.nextLine();
				System.out.println("Enter Address : ");
				String address=sc.nextLine();
				
                User user=new User();
				
				user.setUsername(username);
				user.setPassword(password);
				user.setEmail(email);
				user.setGender(gender);
				user.setMobileNo(mobileNo);
				user.setAddress(address);
				
				String msg=controller.updateUser(user);
				System.out.println(msg);
			}
			
			else if(choice==3)
			{
				System.out.println("Enter Username:");
				String username=sc.nextLine();
				
				String msg=controller.deleteUserByUsername(username);
				System.out.println(msg);
			}
			
			else if(choice==4)
			{
				String msg=controller.deleteAllUsers();
				System.out.println(msg);
			}
		
			else if(choice==5)
			{
				System.out.println("Enter Username");
				String username=sc.nextLine();
				
				User user=controller.getUserByUsername(username);
				System.out.println("Username   : "+user.getUsername());
				System.out.println("Password   : "+user.getPassword());
				System.out.println("Email      : "+user.getEmail());
				System.out.println("Gender     : "+user.getGender());
				System.out.println("Mobile No  : "+user.getMobileNo());
				System.out.println("Address    : "+user.getAddress());
				System.out.println("----------------------------");
			}
			
			else if(choice==6)
			{
				ArrayList<User> users=controller.getAllUsers();
				
			    for(User u:users)
			    {
			    	System.out.println("Username : "+u.getUsername());
			    	System.out.println("Password : "+u.getPassword());
			    	System.out.println("Email    : "+u.getEmail());
			    	System.out.println("Gender   : "+u.getGender());
			    	System.out.println("MobileNo : "+u.getMobileNo());
			    	System.out.println("Address  : "+u.getAddress());
			    	
			    	System.out.println("----------------------------------");
			    	
			    }
			}
			
			else if(choice==7)
			{
				ArrayList<User> femaleUsers=controller.getFemaleUsers();
				
				for(User u:femaleUsers)
				{
					System.out.println("Username : "+u.getUsername());
			    	System.out.println("Password : "+u.getPassword());
			    	System.out.println("Email    : "+u.getEmail());
			    	System.out.println("Gender   : "+u.getGender());
			    	System.out.println("MobileNo : "+u.getMobileNo());
			    	System.out.println("Address  : "+u.getAddress());
			    	
			    	System.out.println("----------------------------------");
				}
				
			}
			
			else if(choice==8)
			{
				ArrayList<User> maleUsers=controller.getMaleUsers();
				
				for(User u:maleUsers)
				{
					System.out.println("Username : "+u.getUsername());
			    	System.out.println("Password : "+u.getPassword());
			    	System.out.println("Email    : "+u.getEmail());
			    	System.out.println("Gender   : "+u.getGender());
			    	System.out.println("MobileNo : "+u.getMobileNo());
			    	System.out.println("Address  : "+u.getAddress());
			    	
			    	System.out.println("----------------------------------");
				}
			}
			
			else if(choice==9)
			{
				System.out.println("Thank you...");
				break;
			}
			
			else
			{
				System.out.println("Invalid choice...");
			}
	    }

		
		
		
	}
	
	
}
package com.entity;

public class User {

	private String username;
	
	private String password;
	
	private String email;
	
	private String gender;
	
	private String mobileNo;
	
	private String address;
	
	
	public User() {
		
	}

	public User(String username, String password, String email, String gender, String mobileNo, String address) {
		super();
		this.username = username;
		this.password = password;
		this.email = email;
		this.gender = gender;
		this.mobileNo = mobileNo;
		this.address = address;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public String getMobileNo() {
		return mobileNo;
	}

	public void setMobileNo(String moblieNo) {
		this.mobileNo = moblieNo;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}
	
	
	
}

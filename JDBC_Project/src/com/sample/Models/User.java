package com.sample.Models;

public class User {
	String fullName;
	String userId;
	String password;
	
	public String getFullName() {
		return fullName;
	}
	public void setFullName(String fullName) {
		this.fullName = fullName;
	}
	public String getUserId() {
		return userId;
	}
	public void setUserId(String userId) {
		this.userId = userId;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public User() {
		super();
		// TODO Auto-generated constructor stub
	}
	public User(String fullName, String userId, String password) {
		super();
		this.fullName = fullName;
		this.userId = userId;
		this.password = password;
	}
	@Override
	public String toString() {
		return "User [fullName=" + fullName + ", userId=" + userId + ", password=" + password + "]";
	}
	
	
	
}

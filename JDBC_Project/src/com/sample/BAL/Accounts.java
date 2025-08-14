package com.sample.BAL;

import com.sample.DAL.AccountsOperations;
import com.sample.Models.*;

public class Accounts {

	public static String Signup(User user)
	{
		if(user.getUserId().length()>0 && 
				user.getPassword().length()>0 && 
				user.getFullName().length()>0)
		{
			if(AccountsOperations.Signup(user))
			{
				return "User Signup Completed Successfully!";
			}
			else
			{
				return "Something Went Wrong!";
			}
		}
		else
		{
			return "Name/UserId/Password is Required";
		}
	}
	
	public static String Login(UserLogin lg)
	{
		if(lg.getUserId().length()>0 && lg.getPassword().length()>0)
		{
			if(AccountsOperations.Login(lg))
			{
				return "Login Successfull!";
			}
			else
			{
				return "InCorrect UserId/Password";
			}
		}
		else
		{
			return "UserId/Password Should not be Blank";
		}
	}
}

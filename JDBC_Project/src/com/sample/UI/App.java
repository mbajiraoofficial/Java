package com.sample.UI;
import java.util.*;

import com.sample.BAL.Accounts;
import com.sample.Models.User;
import com.sample.Models.UserLogin;

public class App {
	static Scanner sc=new Scanner(System.in);
	public static void login()
	{
		System.out.println("Enter UserId:");
		String uid=sc.nextLine();
		
		
		System.out.println("Enter Password:");
		String pwd=sc.nextLine();
		
		UserLogin lg=new UserLogin(uid,pwd);
		
		System.out.println(Accounts.Login(lg));
	}
	
	public static void Signup()
	{
		System.out.println("Enter Name:");
		String name=sc.nextLine();
		
		System.out.println("Enter UserId:");
		String userid=sc.nextLine();
		
		System.out.println("Enter Password:");
		String pwd=sc.nextLine();
		
		User user=new User(name, userid, pwd);
		System.out.println(Accounts.Signup(user));
	}
	
	public static void main(String[] args) {
		
		System.out.println("----------Demo Project----------");
		boolean x=true;
		while(x)
		{
			System.out.println("1.Login\n2.Signup\n0.Exit\nEnter Your Choice:");
			int i=sc.nextInt();
			sc.nextLine();
			switch(i)
			{
			case 1:				
				login();				
				break;
			case 2:
				Signup();
				break;
			case 0:
				x=false;
				break;
			default:
				System.out.println("Incorrect Choice! Please try again");
				break;
			}
		}

	}

}

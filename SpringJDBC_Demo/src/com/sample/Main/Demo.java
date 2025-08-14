package com.sample.Main;

import java.util.List;
import java.util.Scanner;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.sample.Config.AppConfig;
import com.sample.DAO.UsersDAO;
import com.sample.DAO.UsersDAOImpl2;
import com.sample.Models.User;

public class Demo {
	public static ApplicationContext context=
			new AnnotationConfigApplicationContext(AppConfig.class);
	
	public static UsersDAO dao=context.getBean(UsersDAO.class);
	
	public static Scanner sc=new Scanner(System.in);
	

	public static void Insert()
	{
		User user=new User();
		System.out.println("Enter Name:");
		user.setName(sc.nextLine());
		System.out.println("Enter City:");
		user.setCity(sc.nextLine());
		System.out.println("Enter Mobile:");
		user.setMobile(sc.nextLine());
		
		if(dao.Save(user)>0)
		{
			System.out.println("User Details Saved Successfully!");
		}
		else
		{
			System.out.println("Fail to Insert!");
		}
	}
	public static void GetData()
	{
		for(User user:dao.getAll())
		{
			System.out.println(user);
		}
	}
	public static void Update()
	{
		User user=new User();
		System.out.println("Enter Id to Update:");
		user.setId(sc.nextInt());
		sc.nextLine();
		
		System.out.println("Enter Name:");
		user.setName(sc.nextLine());
		System.out.println("Enter City:");
		user.setCity(sc.nextLine());
		System.out.println("Enter Mobile:");
		user.setMobile(sc.nextLine());
		
		if(dao.Update(user)>0)
		{
			System.out.println("User Details Updated Successfully!");
		}
		else
		{
			System.out.println("Fail to Update!");
		}
	}
	public static void Delete()
	{
		
	}
	public static void main(String[] args) {
//		Insert();
		GetData();
		Update();
		GetData();
	}

}

package com.sample.Main;

import java.util.Iterator;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.sample.Config.AppConfig;
import com.sample.Models.User;
import com.sample.Services.UsersService;

public class App {

	public static void main(String[] args) {
		
		ApplicationContext context=new AnnotationConfigApplicationContext(AppConfig.class);
		UsersService srv=context.getBean(UsersService.class);
		for(User user:srv.GetAll())
		{
			System.out.println(user);
		}
		
	}

}

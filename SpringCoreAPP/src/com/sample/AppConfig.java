package com.sample;

import java.util.Scanner;

import org.springframework.context.annotation.*;

@Configuration
@ComponentScan("com.sample")
public class AppConfig {

	@Bean
	public ICICI getICICIObj()
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Bank Full Name:");
		return new ICICI(sc.nextLine());
	}
	
}

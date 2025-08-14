package com.sample;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Demo {

	public static void main(String[] args) {
		
//		IBank citi=new CITI();
//		System.out.println(citi.getROI());
//		
//		IBank hdfc=new HDFC();
//		System.out.println(hdfc.getROI());

//		ApplicationContext context=new ClassPathXmlApplicationContext("bean.xml");
//		IBank obj=(IBank) context.getBean("bankObj");
//		System.out.println(obj.getROI());
		
		
		ApplicationContext ctxt=new AnnotationConfigApplicationContext(AppConfig.class);
		IBank obj1=ctxt.getBean(ICICI.class);
		System.out.println(obj1.getROI());
	}

}

package com.spring.lifecycle;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.AbstractApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class LifecycleMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
	AbstractApplicationContext temp	=new ClassPathXmlApplicationContext("com/spring/lifecycle/lifecycleconfig.xml");
	
	Book bk	= (Book) temp.getBean("Book");
	
	temp.registerShutdownHook();
	
	System.out.println(bk);

	}

}

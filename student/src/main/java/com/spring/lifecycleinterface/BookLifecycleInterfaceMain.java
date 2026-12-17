package com.spring.lifecycleinterface;

import org.springframework.context.support.AbstractApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.spring.lifecycle.Book;

public class BookLifecycleInterfaceMain {
	
	public static void main(String[] args) {
		
		AbstractApplicationContext temp	=new ClassPathXmlApplicationContext("com/spring/lifecycleinterface/lifecycleinterfaceconfig.xml");
		
		BookLifecycleInterface bk	= (BookLifecycleInterface) temp.getBean("BookLifecycleInterface");
		
		temp.registerShutdownHook();
		
		System.out.println(bk);
	}

}

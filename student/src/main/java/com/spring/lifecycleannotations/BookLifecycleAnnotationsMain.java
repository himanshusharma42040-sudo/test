package com.spring.lifecycleannotations;

import org.springframework.context.support.AbstractApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.spring.lifecycleinterface.BookLifecycleInterface;

public class BookLifecycleAnnotationsMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		AbstractApplicationContext temp	=new ClassPathXmlApplicationContext("com/spring/lifecycleannotations/lifecycleannotationsconfig.xml");
		
		BookLifecycleAnnotations bk	= (BookLifecycleAnnotations) temp.getBean("BookLifecycleAnnotations");
		
		temp.registerShutdownHook();
		
		System.out.println(bk);

	}

}

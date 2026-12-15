package com.spring.ref;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class RefTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ApplicationContext app = new ClassPathXmlApplicationContext("com/spring/ref/refconfig.xml");
		
		A temp =(A) app.getBean("refA");
		
		System.out.println(temp);
		
		System.out.println(temp.getEmpID());
		
		System.out.println(temp.getObj().getStId());

	}

}

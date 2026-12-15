package com.groot.ci;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class CiTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ApplicationContext app =new ClassPathXmlApplicationContext("com/groot/ci/ciconfig.xml");
		
		Student student = (Student) app.getBean("st1");
		
		System.out.println(student);

	}

}

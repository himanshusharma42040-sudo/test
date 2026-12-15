package com.spring.emp;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.out.println("-----------------------");

		ApplicationContext app = new ClassPathXmlApplicationContext("com/spring/emp/cconfig.xml");
		
		Employee emp = (Employee) app.getBean("employee1");
		
		System.out.println(emp);
		
		System.out.println(emp.getEmpName());
		
		System.out.println(emp.getEmp());
		
		System.out.println(emp.getAdd());
		
		System.out.println(emp.getEmpAdd());
	}

}

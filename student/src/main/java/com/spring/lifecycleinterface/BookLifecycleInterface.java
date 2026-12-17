package com.spring.lifecycleinterface;

import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;

public class BookLifecycleInterface implements InitializingBean, DisposableBean {
	
	private double price;

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		System.out.println("i am setter method");
		this.price = price;
	}

	public BookLifecycleInterface(double price) {
		super();
		this.price = price;
	}

	public BookLifecycleInterface() {
		super();
		// TODO Auto-generated constructor stub
	}

	@Override
	public String toString() {
		return "Book [price=" + price + "]";
	}

	public void destroy() throws Exception {
		// TODO Auto-generated method stub
		
		 System.out.println("I am destroy method");
		
	}

	public void afterPropertiesSet() throws Exception {
		// TODO Auto-generated method stub
		
		 System.out.println("I am init method");
		
	}
	

}

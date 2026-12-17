package com.spring.lifecycleannotations;

import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;

public class BookLifecycleAnnotations {
	
	private double price;

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	public BookLifecycleAnnotations(double price) {
		super();
		this.price = price;
	}

	public BookLifecycleAnnotations() {
		super();
		// TODO Auto-generated constructor stub
	}

	@Override
	public String toString() {
		return "BookLifecycleAnnotations [price=" + price + "]";
	}
	
	 @PostConstruct
	    public void init() {
	        System.out.println("I am init method");
	    }

	    @PreDestroy
	    public void destroy() {
	        System.out.println("I am destroy method");
	    }

}

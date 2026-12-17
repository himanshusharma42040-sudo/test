package com.spring.lifecycle;

public class Book {
	
	private double price;

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		System.out.println("i am setter method");
		this.price = price;
	}

	public Book(double price) {
		super();
		this.price = price;
	}

	public Book() {
		super();
		// TODO Auto-generated constructor stub
	}

	@Override
	public String toString() {
		return "Book [price=" + price + "]";
	}
	
	public void init() {
		
		System.out.println("i am init method");
	}
	
	public void destroy() {
		
		System.out.println("i am destroy method");
		
	}

}

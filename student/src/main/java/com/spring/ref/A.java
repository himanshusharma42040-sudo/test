package com.spring.ref;

public class A {
	



	private int empID;
	
	private B obj;

	public int getEmpID() {
		return empID;
	}

	public void setEmpID(int empID) {
		this.empID = empID;
	}

	public B getObj() {
		return obj;
	}

	public void setObj(B obj) {
		this.obj = obj;
	}

	public A(int empID, B obj) {
		super();
		this.empID = empID;
		this.obj = obj;
	}

	public A() {
		super();
		// TODO Auto-generated constructor stub
	}

	@Override
	public String toString() {
		return "A [empID=" + empID + ", obj=" + obj + "]";
	} 

	


}

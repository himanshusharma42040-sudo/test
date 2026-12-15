package com.spring.ref;

public class B {
	
	private int stId;

	public int getStId() {
		return stId;
	}

	public void setStId(int stId) {
		this.stId = stId;
	}

	public B() {
		super();
		// TODO Auto-generated constructor stub
	}

	public B(int stId) {
		super();
		this.stId = stId;
	}

	@Override
	public String toString() {
		return "B [stId=" + stId + "]";
	}
	
	

}

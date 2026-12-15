package com.groot.ci;

import java.util.List;
import java.util.Map;
import java.util.Set;

public class Student {
	
	private int stID;
	
	private String stName;
	
	private List<String> stList;
	
	private Set<String> stSet;
	
	private Map<String, String> stMap;

	public Student(int stID, String stName, List<String> stList, Set<String> stSet, Map<String, String> stMap) {
		super();
		this.stID = stID;
		this.stName = stName;
		this.stList = stList;
		this.stSet = stSet;
		this.stMap = stMap;
	}

	public Student() {
		super();
		// TODO Auto-generated constructor stub
	}

	@Override
	public String toString() {
		return "Student [stID=" + stID + ", stName=" + stName + ", stList=" + stList + ", stSet=" + stSet + ", stMap="
				+ stMap + "]";
	}

	
	
	
	
	

}

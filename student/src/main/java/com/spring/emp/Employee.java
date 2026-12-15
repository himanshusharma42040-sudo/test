package com.spring.emp;

import java.util.List;
import java.util.Map;
import java.util.Set;

public class Employee {
	
	private String empName;
	private List<String> emp;
	private Set<String> add;
	private Map<String, String> empAdd;
	
	public String getEmpName() {
		return empName;
	}
	public void setEmpName(String empName) {
		this.empName = empName;
	}
	public List<String> getEmp() {
		return emp;
	}
	public void setEmp(List<String> emp) {
		this.emp = emp;
	}
	public Set<String> getAdd() {
		return add;
	}
	public void setAdd(Set<String> add) {
		this.add = add;
	}
	public Map<String, String> getEmpAdd() {
		return empAdd;
	}
	public void setEmpAdd(Map<String, String> empAdd) {
		this.empAdd = empAdd;
	}
	
	@Override
	public String toString() {
		return "Employee [empName=" + empName + ", emp=" + emp + ", add=" + add + ", empAdd=" + empAdd + "]";
	}
	
	public Employee(String empName, List<String> emp, Set<String> add, Map<String, String> empAdd) {
		super();
		this.empName = empName;
		this.emp = emp;
		this.add = add;
		this.empAdd = empAdd;
	}
	
	public Employee() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
	
	
	
	

}

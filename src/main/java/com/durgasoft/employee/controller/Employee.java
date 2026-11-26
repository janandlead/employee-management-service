package com.durgasoft.employee.controller;

import org.springframework.stereotype.Component;

@Component
public class Employee {
	
	private String name;
	
	private String email;
	
	private String address;
	
	public String display() {
		return "Employee";
	}

}

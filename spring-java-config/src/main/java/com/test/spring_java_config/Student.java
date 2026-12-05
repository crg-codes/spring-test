package com.test.spring_java_config;

public class Student {

	private int id;
	private String name;
	private Address address; //Student depends on address
	
	//Dependency injection through constructor
	public Student(int id, String name, Address address) {
		
		this.id = id;
		this.name = name;
		this.address = address;
	}
	
	  public void displayStudent() {

	        System.out.println("Student ID: " + id);
	        System.out.println("Student Name: " + name);

	        address.displayAddress();
	    }
}

package com.test;

public class Student {
	
	private String name;
	
	

	public Student() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Student(String name) {
		System.out.println("constructor is called");
		this.name = name;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		System.out.println("Setname is called");
		this.name = name;
	}
	
	public void display()
	{
		System.out.println("Hello:"+name);
	}

}

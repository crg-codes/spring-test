package com.test.spring_annotation_config;

import org.springframework.stereotype.Component;

@Component   //Spring managed class
public class Student {
	
	public void display()
	{
		System.out.println("Student is learning Java");
	}

}

package com.test.spring_annotation_config;

import org.springframework.stereotype.Component;

@Component    //Spring managed class
public class Course {
	
	public void coutrseDetails()
	{
		System.out.println("Course: Java full stack");
	}

}

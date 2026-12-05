package com.test.spring_java_config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration //indicates that this class contains the spring configuration
public class AppConfig {

	@Bean  //it tells spring to register the returned address object in its container
	public Address address()
	{
		return new Address("Bangalore","Karnataka");
	}
	
	@Bean  //it tells spring to register the returned address object in its container
	public Address address2()
	{
		return new Address("Kolkata","West Bengal");
	}
	
	@Bean(name = "student1")
	public Student student()
	{
		return new Student(101,"Rahul",address());
	}
	
	@Bean(name = "student2")
	public Student student2()
	{
		return new Student(102,"Kumar",address2());
	}
}

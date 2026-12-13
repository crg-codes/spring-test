package com.example.demo.model;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Entity
public class Student {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	
	@NotNull(message = "Name is mandatory")
	@Size(max = 100, min=10, message = "name must be between 10 to 100 characters" )
	private String name;
	
	@NotEmpty(message = "City can not be empty")
	private String city;
	
	@Email(message = "Invalid email format")
	private String email;
	
	
	@NotEmpty(message = "Password is mandatory")
	@Size(max = 30, min=8, message = "password must be between 8 to 30 characters" )
	private String password;
	
	public Student() {


	}

	public Student(String name, String city) {
		
		this.name = name;
		this.city = city;
	}

	public int getId() {
		return id;
	}

	

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	@Override
	public String toString() {
		return "Student [id=" + id + ", name=" + name + ", city=" + city + "]";
	}
	

}

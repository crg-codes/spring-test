package com.example.demo.service;

import java.util.Optional;

import com.example.demo.model.Student;

public interface StudentService {
	
	Optional<Student> getStudentById(Integer id);
	Student getStudentByName(String name);

}

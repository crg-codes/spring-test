package com.example.demo.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.Student;
import com.example.demo.repository.StudentRepository;

@Service
public class StudentServiceimplementation implements StudentService {


	@Autowired
	private StudentRepository studentRepository;
	
	@Override
	public Optional<Student> getStudentById(Integer id)
	{
		 Optional<Student> student= this.studentRepository.findById(id);
		
		 return student;
				
	}
	
	@Override
	public Student getStudentByName(String name)
	{
		return this.studentRepository.findStudentByName(name);
				
	}
}

package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.Student;
import com.example.demo.repository.StudentRepository;

@RestController
public class StudentController {
	
	
	//Field injection
	@Autowired
	private StudentRepository studentRepository;
	
	
	
	/*
	 * public StudentController(StudentRepository studentRepository) { super();
	 * this.studentRepository = studentRepository; }
	 */


	@RequestMapping("/test")
	public String test()  //Request handler method
	{
		return "This works!";
	}
	
	
	@PostMapping("/student")
	public Student addStudent(@RequestBody Student student )
	{
		//System.out.println(student);
		
		return this.studentRepository.save(student);
	}
	
	
	@GetMapping("/student")
	public List<Student> getAllStudents()
	{
		//System.out.println(student);
		
		return this.studentRepository.findAll();
	}
	
	@DeleteMapping("/student")
	public String deleteAllStudents()
	{
		//System.out.println(student);
		
		 this.studentRepository.deleteAll();
		 return "Successfully deleted!!";
	}

}

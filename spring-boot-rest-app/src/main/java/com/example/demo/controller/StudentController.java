package com.example.demo.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.Student;
import com.example.demo.repository.StudentRepository;
import com.example.demo.service.StudentService;
import com.example.demo.service.StudentServiceimplementation;

import jakarta.validation.Valid;

@RestController
public class StudentController {
	
	
	//Field injection
	@Autowired
	private StudentRepository studentRepository;
	
	
	@Autowired
	private StudentServiceimplementation studentServiceimplementation;
	
	
	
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
	public Student addStudent(@Valid @RequestBody Student student )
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
	
	//http://localhost:9090/student/101
	@GetMapping("/student/{sid}")
	public Student getStudentById(@PathVariable("sid")int id )
	{
		//Optional instance - Null or NotNUll
		
		Optional<Student> student= this.studentServiceimplementation.getStudentById(id);
		
		if(student.isPresent())
		{
			return student.get();
		}
		
		return null;
	}
	
	
	//http://localhost:9090/studentByName?name=AMit
	@GetMapping("/studentByName")
	public Student getStudentByName(@RequestParam("name")String name)
	{
		
		
		Student student= this.studentServiceimplementation.getStudentByName(name);
		
		return student;
	}
	

}

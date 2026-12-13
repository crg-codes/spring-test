package com.example.demo.entity.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.dto.EmployeeRequestDTO;
import com.example.demo.dto.EmployeeResponseDTO;
import com.example.demo.entity.Employee;
import com.example.demo.exceptions.DuplicateEmailException;
import com.example.demo.exceptions.ResourceNotFoundException;
import com.example.demo.repository.EmployeeRepository;

@Service
public class EmployeeServiceImplementation implements EmployeeService {
	
	
	private EmployeeRepository employeeRepositiry;

	public EmployeeServiceImplementation(EmployeeRepository employeeRepositiry) {
		this.employeeRepositiry = employeeRepositiry;
	}
	
	//Entity to Response DTO conversion
	
	public EmployeeResponseDTO convertToDTO(Employee employee)
	{
		return new EmployeeResponseDTO(
				
				employee.getId(),
				employee.getName(),
				employee.getEmail(),
				employee.getDepartment(),
				employee.getSalary()
				);
	}
	
	
	// Request DTO to Entity conversion
	
	private Employee convertTOEntity(EmployeeRequestDTO requestDTO)
	{
		Employee employee=new Employee();
		
		employee.setName(requestDTO.getName());
		employee.setEmail(requestDTO.getEmail());
	    employee.setDepartment(requestDTO.getDepartment());
	    employee.setSalary(requestDTO.getSalary());
	    
	    return employee;
	}
	
	//requestDTO   responseDTO
	public EmployeeResponseDTO createEmployee(EmployeeRequestDTO dto) throws DuplicateEmailException
	{
		if(this.employeeRepositiry.existsByEmail(dto.getEmail()))
		{
			throw new DuplicateEmailException("Employee email already exists:"+dto.getEmail());
		}
		
		Employee employee=convertTOEntity(dto);
		Employee savedEmployee=this.employeeRepositiry.save(employee);
		
		return convertToDTO(savedEmployee);
			
	
	}
	
	
	public List<EmployeeResponseDTO> getAllEmployees()
	{
		return this.employeeRepositiry.findAll()
				.stream()
				.map(this::convertToDTO)
				.toList();
	}
	
	
	public EmployeeResponseDTO getEmployeeById(Long id)
	{
		Employee employee=this.employeeRepositiry.findById(id)
				.orElseThrow(()->
				new ResourceNotFoundException(
						"Employee not found with id: "+id));
		
		return convertToDTO(employee);
	}
	
	
	public EmployeeResponseDTO updateEmployee(Long id,EmployeeRequestDTO dto ) throws DuplicateEmailException
	{
		Employee employee=this.employeeRepositiry.findById(id)
				.orElseThrow(()->
				new ResourceNotFoundException(
						"Employee not found with id: "+id));
		
		if(!employee.getEmail().equals(dto.getEmail()) && 
				this.employeeRepositiry.existsByEmail(dto.getEmail()))		
				
		{
			 throw new DuplicateEmailException(
		                "Email already belongs to another employee"
		            ); 
		}
		
		 employee.setName(dto.getName());
	     employee.setEmail(dto.getEmail());
	     employee.setDepartment(dto.getDepartment());
	     employee.setSalary(dto.getSalary());
	     
	     Employee updated=this.employeeRepositiry.save(employee);
	     
	     return convertToDTO(updated);
	}
	
	
	public void deleteEmployee(Long id)
	{
		Employee employee=this.employeeRepositiry.findById(id)
				.orElseThrow(()->
				new ResourceNotFoundException(
						"Employee not found with id: "+id));	
		
		this.employeeRepositiry.delete(employee);
	}

		

}

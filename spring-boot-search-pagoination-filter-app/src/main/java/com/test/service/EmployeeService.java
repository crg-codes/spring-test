package com.test.service;

import java.util.List;

import org.springframework.data.domain.Page;

import com.test.model.Employee;

public interface EmployeeService {

	public Page<Employee> getEmployees(int page,int size);
	public Page<Employee> getEmployeesBySalary(
            Double salary,
            int page,
            int size) ;
	public List<Employee> filterEmployees(
	        String department,
	        Double minSalary,
	        String city);
	
	public List<Employee> getAllSortedEmployees(
			String sortBy,String direction
			);
}

package com.test.service;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import com.test.model.Employee;
import com.test.model.EmployeeSpecification;
import com.test.repository.EmployeeRepository;

@Service
public class EmployeeServiceImplementation implements EmployeeService {

	@Autowired
	private EmployeeRepository employeeRepository;
	
	
	//100 records - 0 1 2 3 
	@Override
	public Page<Employee> getEmployees(int page, int size) {
		
		Pageable pageable=PageRequest.of(page, size);
		return this.employeeRepository.findAll(pageable);
	}
	
	@Override
	 public Page<Employee> getEmployeesBySalary(
	            Double salary,
	            int page,
	            int size) {

	        Pageable pageable = PageRequest.of(
	            page,
	            size,
	            Sort.by(
	                Sort.Direction.DESC,
	                "salary"
	            )
	        );

	        return this.employeeRepository.findBySalaryGreaterThan(
	            salary,
	            pageable
	        );
	    }
	
	
	public List<Employee> filterEmployees(
	        String department,
	        Double minSalary,
	        String city) {

	    Specification<Employee> specification =
	        EmployeeSpecification.filterEmployees(
	            department,
	            minSalary,
	            city
	        );

	    return this.employeeRepository.findAll(specification);
	}

	@Override
	public List<Employee> getAllSortedEmployees(String sortBy, String direction) {
		Sort sort=direction.equalsIgnoreCase("desc")
				?Sort.by(sortBy).descending():Sort.by(sortBy).ascending();
						
		return this.employeeRepository.findAll(sort);
	}
	}




package com.test.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.test.model.Employee;
import com.test.repository.EmployeeRepository;
import com.test.service.EmployeeService;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

	@Autowired
	private EmployeeRepository employeeRepository ;
	
	@Autowired
	private EmployeeService employeeService; 
	
	@PostMapping
	public Employee createEmployee(@RequestBody Employee employee)
	{
		return this.employeeRepository.save(employee);
	}
	
		@GetMapping("")
		public List<Employee> getAllEmployees()
		{
			return this.employeeRepository.findAll();
		}
	
	//localhost:9090/api/employee/search?name=Rahul
	@GetMapping("/search")
	public List<Employee> searchEmployee(@RequestParam(required = true) String name)
	{
		return this.employeeRepository.findByName(name);
	}
	
	
	//localhost:9090/findbydepartment
	@GetMapping("/findbydepartment")
	public List<Employee> searchEmployeeByDeparatment(@RequestParam(required = true) String department)
	{
		return this.employeeRepository.findByDepartmentNative(department);
	}
	
	
	@GetMapping("/findbycity")
	public List<Employee> searchEmployeeByCity(@RequestParam(required = true) String city)
	{
		return this.employeeRepository.findByCity(city);
	}
	
	@GetMapping("/findbysalarygreaterthan")
	public List<Employee> searchEmployeeByCity(@RequestParam(required = true) Double salary)
	{
		return this.employeeRepository.findBySalaryGreaterThan(salary);
	}
	
	@GetMapping("/page") 
	public Page<Employee> getEmployees(@RequestParam(defaultValue = "0")int page,
									   @RequestParam(defaultValue = "10")int size)
	{
		return this.employeeService.getEmployees(page, size);
	}
	
	
	@GetMapping("/salary")
    public Page<Employee> getEmployeesBySalary(

        @RequestParam Double salary,

        @RequestParam(defaultValue = "0")
        int page,

        @RequestParam(defaultValue = "5")
        int size) {

        return this.employeeService.getEmployeesBySalary(
            salary,
            page,
            size
        );
    }
	
	
	@GetMapping("/filter")
	public List<Employee> filterEmployees(
	        @RequestParam(required = false)
	        String department,

	        @RequestParam(required = false)
	        Double minSalary,

	        @RequestParam(required = false)
	        String city) {

	    return employeeService.filterEmployees(
	        department,
	        minSalary,
	        city
	    );
	}
	
	@GetMapping("/sort")
	public List<Employee> sortEmployee(@RequestParam(defaultValue = "id")String sortBy,
									   @RequestParam(defaultValue = "asc")String direction
			)
	{
		return this.employeeService.getAllSortedEmployees(sortBy, direction);
	}
}

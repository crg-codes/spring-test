package com.test.repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.test.model.Employee;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long>, JpaSpecificationExecutor<Employee>{

	List<Employee> findByName(String name);

	List<Employee> findByDepartment(String department);
	
	List<Employee> findByCity(String city);
	
	//JPQL Query
	@Query("SELECT e from Employee e where e.salary > :salary")
	List<Employee> findBySalaryGreaterThan(@Param("salary") Double salary);
	
	
	//Native SQL query
	@Query(value="SELECT * FROM emp_info WHERE department=:dept",nativeQuery = true)
	List<Employee> findByDepartmentNative(@Param("dept")String dept);
	
	
	List<Employee> findByNameContainingIgnoreCase(String name);
	
	
	
	List<Employee> findEmployeeBySalary(Double salary);

	Page<Employee> findBySalaryGreaterThan(
	        Double salary,
	        Pageable pageable
	    );

}

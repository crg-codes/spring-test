package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.entity.Employee;

//JPA repo privides additional features(Pagination, Internationalization)

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {

	
	boolean existsByEmail(String email);
}

//web
//Standalone
//Custom exception


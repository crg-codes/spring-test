package com.example.demo.entity.service;

import java.util.List;

import com.example.demo.dto.EmployeeRequestDTO;
import com.example.demo.dto.EmployeeResponseDTO;
import com.example.demo.exceptions.DuplicateEmailException;

public interface EmployeeService {
	
	EmployeeResponseDTO createEmployee(EmployeeRequestDTO dto) throws DuplicateEmailException;

    List<EmployeeResponseDTO> getAllEmployees();

    EmployeeResponseDTO getEmployeeById(Long id);

    EmployeeResponseDTO updateEmployee(
            Long id, EmployeeRequestDTO dto) throws DuplicateEmailException;

    void deleteEmployee(Long id);

}

package com.example.demo.controller;


import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;

import com.example.demo.dto.ApiResponse;
import com.example.demo.dto.EmployeeRequestDTO;
import com.example.demo.dto.EmployeeResponseDTO;
import com.example.demo.entity.service.EmployeeService;
import com.example.demo.exceptions.DuplicateEmailException;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private final EmployeeService service;

    public EmployeeController(EmployeeService service) {
        this.service = service;
    }

    // CREATE EMPLOYEE
    @PostMapping
    public ResponseEntity<ApiResponse<EmployeeResponseDTO>>
            createEmployee(@Valid @RequestBody EmployeeRequestDTO dto) throws DuplicateEmailException {

        EmployeeResponseDTO employee = service.createEmployee(dto);

        System.out.println(employee);
        ApiResponse<EmployeeResponseDTO> response =
                new ApiResponse<EmployeeResponseDTO>(
                    true,
                    "Employee created successfully",
                    employee
                );

        return ResponseEntity.status(HttpStatus.CREATED)//201
                .body(response);
    }

    // GET ALL EMPLOYEES
    @GetMapping
    public ResponseEntity<ApiResponse<List<EmployeeResponseDTO>>>
            getAllEmployees() {

        List<EmployeeResponseDTO> employees =
                service.getAllEmployees();

        ApiResponse<List<EmployeeResponseDTO>> response =
                new ApiResponse<List<EmployeeResponseDTO>>(
                    true,
                    "Employees retrieved successfully",
                    employees
                );

        return ResponseEntity.ok(response);
    }

    // GET EMPLOYEE BY ID
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<EmployeeResponseDTO>>
            getEmployeeById(@PathVariable Long id) {

        EmployeeResponseDTO employee =
                service.getEmployeeById(id);

        ApiResponse<EmployeeResponseDTO> response =
                new ApiResponse<EmployeeResponseDTO>(
                    true,
                    "Employee retrieved successfully",
                    employee
                );

        return ResponseEntity.ok(response);
    }

    // UPDATE EMPLOYEE
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<EmployeeResponseDTO>>
            updateEmployee(
                @PathVariable Long id,
                @Valid @RequestBody EmployeeRequestDTO dto) throws DuplicateEmailException {

        EmployeeResponseDTO employee =
                service.updateEmployee(id, dto);

        ApiResponse<EmployeeResponseDTO> response =
                new ApiResponse<EmployeeResponseDTO>(
                    true,
                    "Employee updated successfully",
                    employee
                );

        return ResponseEntity.ok(response);
    }

    // DELETE EMPLOYEE
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>>
            deleteEmployee(@PathVariable Long id) {

        service.deleteEmployee(id);

        ApiResponse<Void> response =
                new ApiResponse<Void>(
                    true,
                    "Employee deleted successfully",
                    null
                );

        return ResponseEntity.ok(response);
    }
}


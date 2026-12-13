package com.example.demo.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.example.demo.dto.ApiResponse;

@RestControllerAdvice
public class GlobalExceptionHandler {
	//handling Resource Not Found
	@ExceptionHandler(ResourceNotFoundException.class)
	public ResponseEntity<ApiResponse<Void>> handleNotFound(ResourceNotFoundException ex)
	{
		ApiResponse<Void> response=new ApiResponse<Void>(
				false, ex.getMessage(), null);	
		
		return ResponseEntity.status(HttpStatus.NOT_FOUND)
				.body(response);
				
	}
	
	
	@ExceptionHandler(DuplicateEmailException.class)
	public ResponseEntity<ApiResponse<Void>> handleDuplicateEmail(DuplicateEmailException ex)
	{
		ApiResponse<Void> response=new ApiResponse<Void>(
				false, ex.getMessage(), null);	
		
		return ResponseEntity.status(HttpStatus.CONFLICT) //409 - conflict
				.body(response);
				
	}
	
	@ExceptionHandler(Exception.class)
	 public ResponseEntity<ApiResponse<Void>> handleGeneralException(
	            Exception ex) {

	        ApiResponse<Void> response = new ApiResponse<>(
	            false,
	            "An unexpected error occurred",
	            null
	        );

	        return ResponseEntity.status(
	            HttpStatus.INTERNAL_SERVER_ERROR //500
	        ).body(response);
	    }
	
	

}

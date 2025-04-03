package com.manam.leave_management.exceptions;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import jakarta.persistence.EntityNotFoundException;

@RestControllerAdvice
	public class GlobalExceptionHandler {

	    @ExceptionHandler(EntityNotFoundException.class)
	    public ResponseEntity<Map<String, Object>> handleEntityNotFoundException(EntityNotFoundException ex) {
	        Map<String, Object> errorResponse = new HashMap<>();
	        errorResponse.put("status", HttpStatus.NOT_FOUND.value());
	        errorResponse.put("error", "Not Found");
	        errorResponse.put("message", ex.getMessage());
	        errorResponse.put("timestamp", new Date());
	        errorResponse.put("status description", "Failed");
	        return new ResponseEntity<>(errorResponse, HttpStatus.NOT_FOUND);
	    }

	    @ExceptionHandler(Exception.class)
	    public ResponseEntity<Map<String, Object>> handleGenericException(Exception ex) {
	        Map<String, Object> errorResponse = new HashMap<>();
	        errorResponse.put("status", HttpStatus.INTERNAL_SERVER_ERROR.value());
	        errorResponse.put("error", "Internal Server Error");
	        errorResponse.put("message", "An unexpected error occurred.");
	        errorResponse.put("timestamp", new Date());
	        errorResponse.put("status description", "Failed");
	        return new ResponseEntity<>(errorResponse, HttpStatus.INTERNAL_SERVER_ERROR);
	    }
	}




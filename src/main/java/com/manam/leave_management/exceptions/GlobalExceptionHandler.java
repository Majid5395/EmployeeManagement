package com.manam.leave_management.exceptions;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.manam.leave_management.enums.ResponseStatus;
import com.manam.leave_management.model.ApiResponse;

import jakarta.persistence.EntityNotFoundException;

@RestControllerAdvice
	public class GlobalExceptionHandler {

	    @ExceptionHandler(EntityNotFoundException.class)
	    public ResponseEntity<ApiResponse<?>> handleEntityNotFoundException(EntityNotFoundException ex) {
	    	
	    	return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ApiResponse.builder()
	    			.status(ResponseStatus.NOT_FOUND.name())
	    			.statusCode(ResponseStatus.NOT_FOUND.code())
	    			.statusDesc(ex.getMessage())
	    			.build());

	    }
	    
	    @ExceptionHandler(IllegalStateException.class)
	    public ResponseEntity<ApiResponse<?>> handleIllegalStateException(IllegalStateException ex) {
	    	
	    	return ResponseEntity.status(HttpStatus.ALREADY_REPORTED).body(ApiResponse.builder()
	    			.status(ResponseStatus.ALREADY_REPORTED.name())
	    			.statusCode(ResponseStatus.ALREADY_REPORTED.code())
	    			.statusDesc(ex.getMessage())
	    			.build());

	    }

	    @ExceptionHandler(AuthenticationFailedException.class)
	    public ResponseEntity<ApiResponse<Void>> handleAuthenticationFailed(AuthenticationFailedException ex) {
	        ApiResponse<Void> response = ApiResponse.<Void>builder()
	                .status(ResponseStatus.UNAUTHORIZED.name())
	                .statusCode(ResponseStatus.UNAUTHORIZED.code())
	                .statusDesc(ex.getMessage())
	                .build();

	        return new ResponseEntity<>(response, HttpStatus.UNAUTHORIZED);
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




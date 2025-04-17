package com.manam.leave_management.controllers;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.manam.leave_management.beans.TblHolidayBean;
import com.manam.leave_management.enums.ResponseStatus;
import com.manam.leave_management.exceptions.AuthenticationFailedException;
import com.manam.leave_management.model.ApiRequest;
import com.manam.leave_management.model.ApiResponse;
import com.manam.leave_management.service.AuthService;
import com.manam.leave_management.service.TblHolidayService;



@RestController
@RequestMapping("/holiday")
public class TblHolidayController {
	
	@Autowired
	TblHolidayService holidayService;
	
	@Autowired
	AuthService authService;
	
	    @PostMapping("/addHoliday")
	    public ResponseEntity<ApiResponse<?>>addHoliday(@RequestBody ApiRequest<TblHolidayBean> request)
	    		throws AuthenticationFailedException {
	    	
			String loginId = request.getLoginId();
			System.out.println("LoginId: " + loginId);
			String token = request.getToken();

			// Check if user is authenticated or not
			// if false
			if (!authService.isAuthenticated(loginId, token)) {
				throw new AuthenticationFailedException("Invalid loginid or token!");
			}

			TblHolidayBean payload = request.getPayload();
	    	
	    	System.out.println("Inside user controller");
	    	TblHolidayBean holidayAdded = holidayService.addHoliday(payload);
	        return ResponseEntity.status(HttpStatus.CREATED)
					.body(ApiResponse.builder().status(ResponseStatus.CREATED.name())
							.statusCode(ResponseStatus.CREATED.code()).statusDesc("Holiday added Success").loginId(loginId)
							.token(token).data(holidayAdded).build());
	    }
	
	    @PostMapping("/updateHoliday")
	    	ResponseEntity<ApiResponse<?>>updateHoliday(@RequestBody ApiRequest<TblHolidayBean> request)
		    		throws AuthenticationFailedException {
		    	
				String loginId = request.getLoginId();
				System.out.println("LoginId: " + loginId);
				String token = request.getToken();

				// Check if user is authenticated or not
				// if false
				if (!authService.isAuthenticated(loginId, token)) {
					throw new AuthenticationFailedException("Invalid loginid or token!");
				}
				TblHolidayBean payload= request.getPayload();
				
				TblHolidayBean update = holidayService.updateHoliday( payload);
				return ResponseEntity.status(HttpStatus.OK)
						.body(ApiResponse.builder().status(ResponseStatus.SUCCESS.name())
								.statusCode(ResponseStatus.SUCCESS.code()).statusDesc("Holiday update successfully")
								.loginId(loginId).token(token).data(update).build());
	    }
	
	  @PostMapping("/getHolidayById")
	  public ResponseEntity<ApiResponse<?>>getHoliday(@RequestBody ApiRequest<TblHolidayBean> request)
	    		throws AuthenticationFailedException {
	    	
			String loginId = request.getLoginId();
			System.out.println("LoginId: " + loginId);
			String token = request.getToken();

			// Check if user is authenticated or not
			// if false
			if (!authService.isAuthenticated(loginId, token)) {
				throw new AuthenticationFailedException("Invalid loginid or token!");
			  }
			TblHolidayBean payload = request.getPayload();
			
			TblHolidayBean holiday = holidayService.fetchHolidayById(payload);	

			 return ResponseEntity.status(HttpStatus.OK)
				.body(ApiResponse.builder().status(ResponseStatus.SUCCESS.name())
					.statusCode(ResponseStatus.SUCCESS.code()).statusDesc("Get holiday by id successfully")
					.loginId(loginId).token(token).data(holiday).build());
	 
	   }

	  @PostMapping("/getAllHoliday")
	  public ResponseEntity<ApiResponse<?>> getAllHoliday(@RequestBody ApiRequest<TblHolidayBean> request)
			        throws AuthenticationFailedException {
			String loginId = request.getLoginId();
			System.out.println("LoginId: " + loginId);
			String token = request.getToken();

			// Check if user is authenticated or not
			// if false
			if (!authService.isAuthenticated(loginId, token)) {
				throw new AuthenticationFailedException("Invalid loginid or token!");
			}
				List<TblHolidayBean> getAll= holidayService.getAllHolidays();
				
				 return ResponseEntity.status(HttpStatus.OK)
					.body(ApiResponse.builder().status(ResponseStatus.SUCCESS.name())
						.statusCode(ResponseStatus.SUCCESS.code()).statusDesc("Get all holiday successfully")
						.loginId(loginId).token(token).data(getAll).build());
	   }
	   
	   @PostMapping("/deleteHoliday")
	   public ResponseEntity<ApiResponse<?>> deleteHoliday(@RequestBody ApiRequest<TblHolidayBean> request) 
		   throws AuthenticationFailedException{
		   
		   String loginId= request.getLoginId();
		   String token = request.getToken();
		   
		   if(!authService.isAuthenticated(loginId, token)) {
			   throw new AuthenticationFailedException("Invaliid loginId or token!");
		   }
		   
		   TblHolidayBean payload = request.getPayload();
		   
		   try {
			   holidayService.deleteHoliday(payload); // Assume it returns boolean

				return ResponseEntity.status(HttpStatus.OK)
						.body(ApiResponse.builder().status(ResponseStatus.SUCCESS.name())
								.statusCode(ResponseStatus.SUCCESS.code()).statusDesc("Holiday deleted successfully")
								.loginId(loginId).token(token).build());
			} catch (Exception ex) {
				return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ApiResponse.builder()
						.status(ResponseStatus.FAILURE.name()).statusCode(ResponseStatus.FAILURE.code())
						.statusDesc("Holiday not found or could not be deleted").loginId(loginId).token(token).build());
			}

	      }
	   }	   
	   
	   
	   



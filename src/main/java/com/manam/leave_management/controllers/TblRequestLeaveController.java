package com.manam.leave_management.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;


import com.manam.leave_management.beans.TblRequestLeaveBean;


import com.manam.leave_management.enums.ResponseStatus;
import com.manam.leave_management.exceptions.AuthenticationFailedException;
import com.manam.leave_management.model.ApiRequest;
import com.manam.leave_management.model.ApiResponse;
import com.manam.leave_management.service.AuthService;
import com.manam.leave_management.service.TblLeaveRequestService;

import jakarta.persistence.EntityNotFoundException;

@RestController
@RequestMapping("/requestLeave")
public class TblRequestLeaveController {
	
	@Autowired
	TblLeaveRequestService  leaveRequestService;
	
	 @Autowired
	  AuthService authService;
	
	// it will create leave or work from home request
	@PostMapping("/applyLeave")
//	@RoleRequired({"ADMIN", "HR","EMPLOYEE"})
	 public ResponseEntity<ApiResponse<?>> applyLeave(@RequestBody ApiRequest<TblRequestLeaveBean> requestBean) 
			 throws AuthenticationFailedException {
		System.out.println("inside controller"+ requestBean);
		 String loginId=requestBean.getLoginId();
		 String token = requestBean.getToken();
		  // Check if user is authenticated or not 
		  //if false
		 if(!authService.isAuthenticated(loginId, token)) {
			 throw new AuthenticationFailedException("Invalid loginId or Token");
		 }
		 TblRequestLeaveBean paylod = requestBean.getPayload();
		 TblRequestLeaveBean leaveApplay = leaveRequestService.applyLeave(paylod);
		 
			 
		 return ResponseEntity.status(HttpStatus.OK)
	    		  .body(ApiResponse.builder()
	    				  .status(ResponseStatus.CREATED.name())
	    				  .statusCode(ResponseStatus.CREATED.code())
	    				  .statusDesc("leaveApplay added Success")
	    				  .loginId(loginId)
	    				  .token(token)
	    				  .data(leaveApplay) 
	    				  .build());
	}
	// decision
	
	
	@PostMapping("/decide")
//	@RoleRequired({"ADMIN", "HR"})
	public ResponseEntity<ApiResponse<?>> decideLeave(@RequestBody ApiRequest<TblRequestLeaveBean> requestBean)
	        throws Exception {
		System.out.println("inside controller"+ requestBean);
	    String loginId = requestBean.getLoginId();
	    String token = requestBean.getToken();
	    TblRequestLeaveBean payload = requestBean.getPayload();

	    if (!authService.isAuthenticated(loginId, token)) {
	        throw new AuthenticationFailedException("Invalid loginId or Token");
	    }
	    
	    // check roles
	    
	    if(!authService.isHrOrAdmin(loginId)) {
	    	throw new AuthenticationFailedException("You dont have permission to decide");
	    }
	
	    
	    TblRequestLeaveBean decideApplay = leaveRequestService.decideLeaveRequest2(payload, loginId);
		

	    return ResponseEntity.status(HttpStatus.OK)
	            .body(ApiResponse.builder()
	                    .status(ResponseStatus.SUCCESS.name())
	                    .statusCode(ResponseStatus.SUCCESS.code())
	                    .statusDesc("Leave decision processed successfully")
	                    .loginId(loginId)
	                    .token(token)
	                    .data(decideApplay)
	                    .build());
	}
	
	@PostMapping("/deleteLeave")
	public ResponseEntity<ApiResponse<?>> softDeleteLeave(@RequestBody ApiRequest<TblRequestLeaveBean> requestBean)
	        throws AuthenticationFailedException {

	    String loginId = requestBean.getLoginId();
	    String token = requestBean.getToken();

	    if (!authService.isAuthenticated(loginId, token)) {
	        throw new AuthenticationFailedException("Invalid loginId or token");
	    }

	    TblRequestLeaveBean payload = requestBean.getPayload();

	    try {
	        leaveRequestService.softDeleteRequest(payload); // now void method
	        return ResponseEntity.status(HttpStatus.OK)
	                .body(ApiResponse.builder()
	                        .status(ResponseStatus.SUCCESS.name())
	                        .statusCode(ResponseStatus.SUCCESS.code())
	                        .statusDesc("Leave request soft-deleted successfully")
	                        .loginId(loginId)
	                        .token(token)
	                        .build());
	    } catch (EntityNotFoundException e) {
	        return ResponseEntity.status(HttpStatus.NOT_FOUND)
	                .body(ApiResponse.builder()
	                        .status(ResponseStatus.FAILURE.name())
	                        .statusCode(ResponseStatus.FAILURE.code())
	                        .statusDesc(e.getMessage())
	                        .loginId(loginId)
	                        .token(token)
	                        .build());
	    }
	}
	
	
	@PutMapping("/updateLeave")

	public ResponseEntity<ApiResponse<?>> updateLeave(@RequestBody ApiRequest<TblRequestLeaveBean> requestBean)
	        throws AuthenticationFailedException {
	    System.out.println("inside updateLeave controller: " + requestBean);
	    
	    String loginId = requestBean.getLoginId();
	    String token = requestBean.getToken();
	    
	    // Check if user is authenticated
	    if (!authService.isAuthenticated(loginId, token)) {
	        throw new AuthenticationFailedException("Invalid loginId or Token");
	    }

	    TblRequestLeaveBean payload = requestBean.getPayload();
	    TblRequestLeaveBean updatedLeave = leaveRequestService.updateLeave(payload);

	    return ResponseEntity.status(HttpStatus.OK)
	            .body(ApiResponse.builder()
	                    .status(ResponseStatus.SUCCESS.name())
	                    .statusCode(ResponseStatus.SUCCESS.code())
	                    .statusDesc("Leave request updated successfully")
	                    .loginId(loginId)
	                    .token(token)
	                    .data(updatedLeave)
	                    .build());
	}
	@PostMapping("/allRequest")
	public ResponseEntity<ApiResponse<?>> getAllRequest(@RequestBody ApiRequest<TblRequestLeaveBean> requestBean)
            throws AuthenticationFailedException{
		System.out.println("inside getAllRequst controller "+ requestBean);
		
		String loginId= requestBean.getLoginId();
		String token= requestBean.getToken();
		
		// check if the user is Authenticated 
		
		if(!authService.isAuthenticated(loginId, token)) {
			throw new AuthenticationFailedException("Invalid loginId or token");
		}
		List<TblRequestLeaveBean> allLeave = leaveRequestService.getAllLeaveRequest();
		
		return ResponseEntity.status(HttpStatus.OK)
				.body(ApiResponse.builder().status(ResponseStatus.SUCCESS.name())
						.statusCode(ResponseStatus.SUCCESS.code()).statusDesc("Request added Success").loginId(loginId)
						.token(token).data(allLeave).build());
	}
}

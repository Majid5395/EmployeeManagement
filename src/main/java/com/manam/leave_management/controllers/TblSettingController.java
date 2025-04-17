package com.manam.leave_management.controllers;

import java.io.ObjectInputFilter.Status;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.manam.leave_management.beans.TblHolidayBean;
import com.manam.leave_management.beans.TblSettingBean;
import com.manam.leave_management.configuration.RoleRequired;
import com.manam.leave_management.enums.ResponseStatus;
import com.manam.leave_management.exceptions.AuthenticationFailedException;
import com.manam.leave_management.model.ApiRequest;
import com.manam.leave_management.model.ApiResponse;
import com.manam.leave_management.service.AuthService;
import com.manam.leave_management.service.TblSettingService;

import jakarta.persistence.EntityNotFoundException;

@RestController
@RequestMapping("/setting")
public class TblSettingController {

	@Autowired
	TblSettingService tblSettingService;

	@Autowired
	AuthService authService;

	@PostMapping("/addSetting")
	// @RoleRequired({"ADMIN", "HR"})
	public ResponseEntity<ApiResponse<?>> addSetting(@RequestBody ApiRequest<TblSettingBean> request)
			throws AuthenticationFailedException {

		String loginId = request.getLoginId();
		System.out.println("LoginId: " + loginId);
		String token = request.getToken();

		// Check if user is authenticated or not
		// if false
		if (!authService.isAuthenticated(loginId, token)) {
			throw new AuthenticationFailedException("Invalid loginid or token!");
		}

		TblSettingBean payload = request.getPayload();

		System.out.println("Inside user controller");
		TblSettingBean settingAdded = tblSettingService.addSetting(payload);

		return ResponseEntity.status(HttpStatus.CREATED)
				.body(ApiResponse.builder().status(ResponseStatus.CREATED.name())
						.statusCode(ResponseStatus.CREATED.code()).statusDesc("Setting added Success").loginId(loginId)
						.token(token).data(settingAdded).build());
	}

	@PostMapping("/getAllSetting")
	public ResponseEntity<ApiResponse<?>> getAllSetting(@RequestBody ApiRequest<TblSettingBean> request)
			throws AuthenticationFailedException {

		String loginId = request.getLoginId();
		System.out.println("LoginId: " + loginId);
		String token = request.getToken();

		// Check if user is authenticated or not
		// if false
		if (!authService.isAuthenticated(loginId, token)) {
			throw new AuthenticationFailedException("Invalid loginid or token!");
		}

		List<TblSettingBean> res = tblSettingService.getAllSettings();

		return ResponseEntity.status(HttpStatus.OK)
				.body(ApiResponse.builder().status(ResponseStatus.SUCCESS.name())
						.statusCode(ResponseStatus.SUCCESS.code()).statusDesc(" Get all Setting Success").loginId(loginId)
						.token(token).data(res).build());

	}

	@PostMapping("/updateSetting")
	public ResponseEntity<ApiResponse<?>> updateSetting(@RequestBody ApiRequest<TblSettingBean> requset)
			throws AuthenticationFailedException {
		String loginId = requset.getLoginId();
		String token = requset.getToken();

		if (!authService.isAuthenticated(loginId, token)) {
			throw new AuthenticationFailedException("Invalid loginid or token");

		}
		TblSettingBean payload = requset.getPayload();
		TblSettingBean update = tblSettingService.updateSettings(payload);

		return ResponseEntity.status(HttpStatus.OK)
				.body(ApiResponse.builder().status(ResponseStatus.SUCCESS.name())
						.statusCode(ResponseStatus.SUCCESS.code()).statusDesc("Setting update successfully")
						.loginId(loginId).token(token).data(update).build());
	}

	@PostMapping("/deleteSetting")
	public ResponseEntity<ApiResponse<?>> deleteSetting(@RequestBody ApiRequest<TblSettingBean> request)
			throws AuthenticationFailedException {

		String loginId = request.getLoginId();
		String token = request.getToken();

		if (!authService.isAuthenticated(loginId, token)) {
			throw new AuthenticationFailedException("Invalid loginid or token");
		}

		TblSettingBean payload = request.getPayload();

		try {
			tblSettingService.deleteSetting(payload); // Assume it returns boolean

			return ResponseEntity.status(HttpStatus.OK)
					.body(ApiResponse.builder().status(ResponseStatus.SUCCESS.name())
							.statusCode(ResponseStatus.SUCCESS.code()).statusDesc("Setting deleted successfully")
							.loginId(loginId).token(token).build());
		} catch (Exception ex) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ApiResponse.builder()
					.status(ResponseStatus.FAILURE.name()).statusCode(ResponseStatus.FAILURE.code())
					.statusDesc("Setting not found or could not be deleted").loginId(loginId).token(token).build());
		}

	}

	// todo: update delete

//  
//  
//  @GetMapping("/getAllSetting")
//  public  ResponseEntity<ApiResponse<?>> getAllSetting(@RequestHeader HttpHeaders headers) {
//	  
//	  
//	  headers.get("test");
//	  
//	  List<TblSettingBean> res = tblSettingService.getAllSettings();
//	  
//	  return ResponseEntity.status(HttpStatus.OK).body(
//			  ApiResponse.builder()
//			  .status(ResponseStatus.CREATED.name())
//			  .statusCode(ResponseStatus.CREATED.code())
//			  .statusDesc("Setting added Success")
//			  .loginId(loginId)
//			  .token(token)
//			  .data(res) 
//			  .build()
//			  );
//	  
//	 
//  }
//  
//  @PutMapping("/updateSetting/{id}")
//  public ResponseEntity<TblSettingBean> updateSetting(@PathVariable("id") Long id, @RequestBody TblSettingBean settingBean) {
//	  TblSettingBean updatedSetting = tblSettingService.updateSettings(id, settingBean);
//      return ResponseEntity.ok(updatedSetting);
//  }
//  
//  @DeleteMapping("/deleteSetting/{id}")
//  public ResponseEntity<Map<String, Object>> deleteSetting(@PathVariable("id") Long id) {
//      return tblSettingService.deleteSetting(id);
//  }
// 
}

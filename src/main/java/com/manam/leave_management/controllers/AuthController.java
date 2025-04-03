package com.manam.leave_management.controllers;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.manam.leave_management.beans.AuthBean;
import com.manam.leave_management.entity.TblUser;
import com.manam.leave_management.service.AuthService;


@RestController
@RequestMapping("/auth")
public class AuthController {
	@Autowired
	private AuthService authService;
	
	
//	  @PostMapping("/signup")
//	    public ResponseEntity<TblUser> signup(@RequestParam String email, @RequestParam String password) {
//	        return ResponseEntity.ok(authService.signup(email, password));
//	    }

	    @PostMapping("/login")
	    public ResponseEntity<TblUser> login(@RequestBody AuthBean bean) {
	        return ResponseEntity.ok(authService.login(bean));
	    }
}
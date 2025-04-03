//package com.manam.leave_management.security;
//
//import java.util.Collections;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.RequestParam;
//
//public class AuthController {
//
//    @Autowired
//    private AuthService authService;
//
//    @PostMapping("/login")
//    public ResponseEntity<Map<String, String>> login(@RequestParam String email, @RequestParam String password) {
//        String token = authService.loginUser(email, password);
//        return ResponseEntity.ok(Collections.singletonMap("token", token));
//    }
//
//}

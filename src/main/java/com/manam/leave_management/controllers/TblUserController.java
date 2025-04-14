package com.manam.leave_management.controllers;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.manam.leave_management.beans.TblUserBean;
import com.manam.leave_management.configuration.RoleRequired;
import com.manam.leave_management.service.TblUserService;

@RestController
@RequestMapping("/users")
public class TblUserController {

    @Autowired
    private TblUserService tblUserService;

    // Create a new user
    @PostMapping("/saveuser")
	@RoleRequired({"ADMIN", "HR"})
    public ResponseEntity<TblUserBean> saveUser(@RequestBody TblUserBean newUser) {
    	System.out.println("Inside user controller");
        TblUserBean savedUser = tblUserService.saveUser(newUser);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedUser);
    }
    // Update user (Admin only)
    @PutMapping("/updateuser/{id}")
    public ResponseEntity<TblUserBean> updateUser(@PathVariable("id") Long id, @RequestBody TblUserBean updatedUser) {
        TblUserBean updated = tblUserService.updateUser(id, updatedUser);
        return ResponseEntity.ok(updated);
    }
	
    
  // Delete user (Admin only)
  @DeleteMapping("/deleteuser/{id}")
  
  public ResponseEntity<Map<String, Object>> deleteUser(@PathVariable("id") Long id) {
      return tblUserService.deleteUser(id);
  }

//  public ResponseEntity<String> deleteUser(@PathVariable("id") Long id) {
//      boolean success = tblUserService.deleteUser(id);
//      return success ? ResponseEntity.ok("User deleted successfully") :
//              ResponseEntity.status(HttpStatus.FORBIDDEN).body("Access Denied");
//  }
//  
// Get user by ID
@GetMapping("/getuserbyid/{id}")
public ResponseEntity<TblUserBean> getUserById(@PathVariable("id") Long id) {
    TblUserBean user = tblUserService.getUserById(id);
    return ResponseEntity.ok(user);
}


// Get all users (Admin only)
@GetMapping("/getAllUser")
public ResponseEntity<List<TblUserBean>> getAllUsers() {
  return ResponseEntity.ok(tblUserService.getAllUsers());
}


    // Login and get token
//    @PostMapping("/login")
//    public ResponseEntity<?> login(@RequestParam String email, @RequestParam String password) {
//        String token = tblUserService.login(email, password);
//        return ResponseEntity.ok().body(token);
//    }
//




}





















//package com.manam.leave_management.controllers;
//
//import java.util.HashMap;
//import java.util.List;
//import java.util.Map;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.web.bind.annotation.DeleteMapping;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.PathVariable;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.PutMapping;
//import org.springframework.web.bind.annotation.RequestBody;
//import org.springframework.web.bind.annotation.RequestHeader;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RequestParam;
//import org.springframework.web.bind.annotation.RestController;
//
//
//import com.manam.leave_management.beans.TblUserBean;
//import com.manam.leave_management.entity.TblUser;
//
//@RestController
//@RequestMapping("/users")
//public class TblUserController {
//
//    @Autowired
//    private TblUserService tblUserService;
//
//    // Create a new user
//    @PostMapping("/")
//    public TblUser saveUser(@RequestBody TblUser newUser) {
//        return tblUserService.saveUser(newUser);
//    }
//
//    // Login and get token
//    @PostMapping("/login")
//    public Map<String, Object> login(@RequestParam String email, @RequestParam String password) {
//        String token = tblUserService.login(email, password);
//        Map<String, Object> response = new HashMap<>();
//        response.put("token", token);
//        return response;
//    }
//
//    // Get user by ID
//    @GetMapping("/{id}")
//    public TblUser getUserById(@PathVariable Long id, @RequestHeader("Authorization") String token) {
//        return tblUserService.getUserById(id, token);
//    }
//
//    // Get all users (Admin only)
//    @GetMapping("/")
//    public List<TblUser> getAllUsers(@RequestHeader("Authorization") String token) {
//        return tblUserService.getAllUsers(token);
//    }
//
//    // Update user (Admin only)
//    @PutMapping("/{id}")
//    public TblUser updateUser(@PathVariable Long id, @RequestBody TblUser updatedUser,
//                              @RequestHeader("Authorization") String token) {
//        return tblUserService.updateUser(id, updatedUser, token);
//    }
//
//    // Delete user (Admin only)
//    @DeleteMapping("/{id}")
//    public Map<String, String> deleteUser(@PathVariable Long id, @RequestHeader("Authorization") String token) {
//        boolean success = tblUserService.deleteUser(id, token);
//        Map<String, String> response = new HashMap<>();
//        response.put("status", success ? "User deleted successfully" : "Access Denied");
//        return response;
//    }
//}
package com.manam.leave_management.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import com.manam.leave_management.beans.AuthBean;
import com.manam.leave_management.entity.TblUser;
import com.manam.leave_management.repository.TblUserRepository;



@Service
public class AuthService {
    @Autowired
    private final TblUserRepository userRepository;

    @Autowired
//    private final SecurityConfigEncode securityConfigEncode;

    // Constructor-based dependency injection
    public AuthService(TblUserRepository userRepository) {
        this.userRepository = userRepository;
//        this.securityConfigEncode = securityConfigEncode;
    }

//    public TblUser signup(String email, String password) {
//        // Check if the email is already registered
//        if (userRepository.findByEmailId(email) != null) {
//            throw new RuntimeException("Email already registered!");
//        }
//
//        TblUser user = new TblUser();
//        user.setEmailId(email);
//        // Encrypt the password before saving
//        user.setPassword(securityConfigEncode.passwordEncoder().encode(password)); 
//        user.generateNewToken(); // Generate a new token for the user
//        
//        return userRepository.save(user); // Save the user to the repository
//    }

    public TblUser login(AuthBean bean) {
    	// Get emailId and password from AuthBean
      String email= bean.getEmailId();
      String password = bean.getPassword();
        // Find the user by email
        TblUser user = userRepository.findByEmailId(email);
       // checking the user is present or not 
        if (user == null) {
            throw new RuntimeException("Invalid email or password!");
        }

        // Directly compare the provided password with the stored password (without encryption)
        if (!password.equals(user.getPassword())) {
            throw new RuntimeException("Invalid email or password!");
        }

        // Generate new token after successful login
        user.generateNewToken();
        return userRepository.save(user); // Save the updated user with new token
    }


}

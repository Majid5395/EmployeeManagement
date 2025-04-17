package com.manam.leave_management.service;

import java.util.List;
import java.util.Optional;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import com.manam.leave_management.beans.AuthBean;
import com.manam.leave_management.entity.TblRole;
import com.manam.leave_management.entity.TblUser;
import com.manam.leave_management.enums.RoleName;
import com.manam.leave_management.exceptions.AuthenticationFailedException;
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
      String loginId= bean.getLoginId();
      String password = bean.getPassword();
        // Find the user by email
        TblUser user = userRepository.findByLoginId(loginId);
       // checking the user is present or not 
        if (user == null) {
            throw new AuthenticationFailedException("Invalid email or password!");
        }

        // Directly compare the provided password with the stored password (without encryption)
        if (!password.equals(user.getPassword())) {
            throw new AuthenticationFailedException("Invalid email or password!");
        }

        // Generate new token after successful login
        user.generateNewToken();
        return userRepository.save(user); // Save the updated user with new token
    }

    
    
    // todo: check authentication
    public boolean isAuthenticated(String loginId, String token) {
    	TblUser user=userRepository.findByLoginIdAndToken(loginId, token);
    	if(user!=null) {
    		return true;
    	}
    	return false;
    }

	public boolean isHrOrAdmin(String loginId) {
		// TODO Auto-generated method stub
		TblUser user = userRepository.findByLoginId(loginId);
		Set<TblRole> roles = user.getRoles();
		
		System.out.println("roles found: " + roles);
		
		boolean result = false;
		for (TblRole tblRole : roles) {
			if(tblRole.getRoleName().equals(RoleName.HR) || tblRole.getRoleName().equals(RoleName.ADMIN)) {
				System.out.println("matched");
				result = true;
			}
			
		}
		
		return result;
	}

}

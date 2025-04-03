//package com.manam.leave_management.security;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//
//import com.manam.leave_management.entity.TblUser;
//import com.manam.leave_management.repository.TblUserRepository;
//@Service
//public class AuthService {
//
//    @Autowired
//    private TblUserRepository userRepository;
//
//    @Autowired
//    private PasswordEncoder passwordEncoder;
//
//    public String loginUser(String email, String password) {
//        TblUser user = userRepository.findByEmailId(email)
//                .orElseThrow(() -> new UsernameNotFoundException("User not found"));
//
//        if (!passwordEncoder.matches(password, user.getPassword())) {
//            throw new RuntimeException("Invalid credentials");
//        }
//
//        return user.getToken(); // Return stored token
//    }
//
//    public boolean validateToken(String token) {
//        return userRepository.findByToken(token).isPresent();
//    }
//
//    public TblUser getUserByToken(String token) {
//        return userRepository.findByToken(token)
//                .orElseThrow(() -> new RuntimeException("Invalid token"));
//    }
//}
//

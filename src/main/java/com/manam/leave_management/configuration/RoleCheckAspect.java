package com.manam.leave_management.configuration;


import com.manam.leave_management.entity.TblUser;
import com.manam.leave_management.repository.TblUserRepository;

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.*;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ResponseStatusException;

import java.lang.reflect.Method;
import java.util.Set;
import java.util.stream.Collectors;

@Aspect
@Component
public class RoleCheckAspect {

    private final HttpServletRequest request = null;
    private final TblUserRepository userRepository = null;

    @Before("@annotation(com.manam.leave_management.auth.RoleRequired)")
    public void checkUserRole(JoinPoint joinPoint) {
    	System.out.println("Inside aspect");
        String loginId = request.getHeader("loginId");
        String token = request.getHeader("token");

        if (loginId == null || token == null) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Missing loginId or token");
        }

        TblUser user = userRepository.findByLoginIdAndToken(loginId, token);
        		if (user == null) {
        		    throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid credentials");
        		}

        Method method = ((MethodSignature) joinPoint.getSignature()).getMethod();
        RoleRequired roleRequired = method.getAnnotation(RoleRequired.class);

        Set<String> userRoles = user.getRoles().stream()
        	    .map(role -> role.getRoleName().name()) 
        	    .collect(Collectors.toSet());


        for (String allowedRole : roleRequired.value()) {
            if (userRoles.contains(allowedRole.toUpperCase())) {
                return; // Role match found
            }
        }

        throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Access denied. Required role: " + String.join(", ", roleRequired.value()));
    }
}

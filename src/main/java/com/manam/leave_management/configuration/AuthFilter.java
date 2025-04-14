//package com.manam.leave_management.configuration;
//
//import javax.servlet.FilterChain;
//import javax.servlet.ServletException;
//import javax.servlet.http.HttpServletRequest;
//import javax.servlet.http.HttpServletResponse;
//import javax.servlet.Filter;
//import javax.servlet.annotation.WebFilter;
//import java.io.IOException;
//
//import org.springframework.stereotype.Component;
//
//@Component
//@WebFilter(urlPatterns = "/api/*") // Applies to all /api/* endpoints
//public class AuthFilter implements Filter {
//
//    @Override
//    public void doFilter(
//            javax.servlet.ServletRequest request,
//            javax.servlet.ServletResponse response,
//            FilterChain chain
//    ) throws IOException, ServletException {
//
//        HttpServletRequest httpRequest = (HttpServletRequest) request;
//        HttpServletResponse httpResponse = (HttpServletResponse) response;
//
//        String loginId = httpRequest.getHeader("loginId");
//        String token = httpRequest.getHeader("token");
//
//        if (loginId == null || token == null || !isValidToken(loginId, token)) {
//            httpResponse.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
//            httpResponse.getWriter().write("Invalid loginId or token");
//            return;
//        }
//
//        // If valid, continue processing the request
//        chain.doFilter(request, response);
//    }
//
//    private boolean isValidToken(String loginId, String token) {
//        // TODO: Add your actual logic here (e.g., DB lookup, cache check, UUID verification, etc.)
//        return token.equals("valid-token-for-" + loginId); // Example logic
//    }
//}

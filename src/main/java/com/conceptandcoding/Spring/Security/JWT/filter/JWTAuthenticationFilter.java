package com.conceptandcoding.Spring.Security.JWT.filter;

import java.io.IOException;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.filter.OncePerRequestFilter;

import com.conceptandcoding.Spring.Security.JWT.dto.LoginRequest;
import com.conceptandcoding.Spring.Security.JWT.utils.JWTUtil;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import tools.jackson.databind.ObjectMapper;

public class JWTAuthenticationFilter extends OncePerRequestFilter{

    private final Log logger = LogFactory.getLog(this.getClass());


    private final AuthenticationManager authenticationManager;

    private final JWTUtil jwtUtil;

    public JWTAuthenticationFilter(AuthenticationManager authenticationManager, JWTUtil jwtUtil) {
        this.authenticationManager = authenticationManager;
        this.jwtUtil = jwtUtil;
    }


    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws IOException, ServletException{

        logger.info("Inside JWTAuthenticationFilter.java doFilterInternal Method");

        if(!request.getServletPath().equals("/generate-token")){
            filterChain.doFilter(request, response);
            return;
        }

        ObjectMapper objectMapper=new ObjectMapper();
        LoginRequest loginRequest= objectMapper.readValue(request.getInputStream(), LoginRequest.class);
        logger.info("Login Request Object : "+ loginRequest);
        UsernamePasswordAuthenticationToken authToken=
            new UsernamePasswordAuthenticationToken(loginRequest.username(), loginRequest.password());
        
        logger.info("UsernamePasswordAuthenticationToken Object : "+ authToken);
        
        Authentication authResult=authenticationManager.authenticate(authToken);

        if(authResult.isAuthenticated()){
            String token=jwtUtil.generateToken(authResult.getName(),15);
            logger.info("Token Genereated : "+token);
            response.setHeader("Authorization", "Bearer "+token); 
        }

        String refreshToken= jwtUtil.generateToken(authResult.getName(), 1);
        // Set Refresh Token in Http Only 
        // We can also send it in response body but then client has to store it in local storage or in memory
        logger.info("Refresh Token Genereated : "+refreshToken);

        Cookie refreshCookie= new Cookie("refreshToken", refreshToken);
        refreshCookie.setHttpOnly(true);
        refreshCookie.setSecure(true);
        refreshCookie.setPath("/refresh-token");
        refreshCookie.setMaxAge(60);
        response.addCookie(refreshCookie);
    }
    
}

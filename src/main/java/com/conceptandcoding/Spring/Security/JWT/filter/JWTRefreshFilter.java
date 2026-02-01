package com.conceptandcoding.Spring.Security.JWT.filter;

import java.io.IOException;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.core.Authentication;
import org.springframework.web.filter.OncePerRequestFilter;

import com.conceptandcoding.Spring.Security.JWT.token.JwtAuthenticationToken;
import com.conceptandcoding.Spring.Security.JWT.utils.JWTUtil;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class JWTRefreshFilter extends OncePerRequestFilter {

    private AuthenticationManager authenticationManager;
    private JWTUtil jwtUtil;

    public JWTRefreshFilter(AuthenticationManager authenticationManager, JWTUtil jwtUtil) {
        this.authenticationManager = authenticationManager;
        this.jwtUtil = jwtUtil;
    }



    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {

        if(!request.getServletPath().equals("/refresh-token")){
            filterChain.doFilter(request, response);
            return;
        }
        String refreshToken= extractJwtfromRequest(request);
        if(refreshToken==null){
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED); 
            return;
        }
        JwtAuthenticationToken jwtAuthenticationToken=new JwtAuthenticationToken(null, refreshToken);
        Authentication authResult=authenticationManager.authenticate(jwtAuthenticationToken);
        if(authResult.isAuthenticated()){
            String newToken= jwtUtil.generateToken(authResult.getName(), 10);
            response.setHeader("Authorization", "Bearer "+newToken);
        }


    }

    private String extractJwtfromRequest(HttpServletRequest request){
        Cookie[] cookies=request.getCookies();
        if(cookies==null){
            return null;
        }
        String refreshToken=null;

        for(Cookie cookie : cookies){
            if("refreshToken".equals(cookie.getName())){
                refreshToken=cookie.getValue();
            }
        }
        return refreshToken;

    }
    
}

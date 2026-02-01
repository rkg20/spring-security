package com.conceptandcoding.Spring.Security.JWT.config;

import java.util.Arrays;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;

import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.conceptandcoding.Spring.Security.JWT.authenticationProviders.JWTAuthenticationProvider;
import com.conceptandcoding.Spring.Security.JWT.filter.JWTAuthenticationFilter;
import com.conceptandcoding.Spring.Security.JWT.filter.JWTRefreshFilter;
import com.conceptandcoding.Spring.Security.JWT.filter.JWTValidationFilter;
import com.conceptandcoding.Spring.Security.JWT.token.JwtAuthenticationToken;
import com.conceptandcoding.Spring.Security.JWT.utils.JWTUtil;



@Configuration
@EnableWebSecurity
public class SecurityConfig  {

    private final Log logger = LogFactory.getLog(this.getClass());


    private JWTUtil jwtUtil;
    private UserDetailsService userDetailsService;

    @Autowired
    public SecurityConfig(JWTUtil jwtUtil, UserDetailsService userDetailsService){
        this.jwtUtil=jwtUtil;
        this.userDetailsService=userDetailsService;
    }

    @Bean
    public JWTAuthenticationProvider jwtAuthenticationProvider(){
        logger.info("Inside SecurityConfig.java JWTAuthenticationProvider Method");

        return new JWTAuthenticationProvider(jwtUtil, userDetailsService);
    }
    

    @Bean
    public DaoAuthenticationProvider daoAuthenticationProvider(){

        
        DaoAuthenticationProvider provider = new DaoAuthenticationProvider(userDetailsService);
        // provider.setUserDetailsService(userDetailsService);
        provider.setPasswordEncoder(passwordEncoder());
        
        return provider;

    }


    @Bean
    PasswordEncoder passwordEncoder(){
       return new BCryptPasswordEncoder();
    }

    @Bean
    SecurityFilterChain securityFilterChain(HttpSecurity http, AuthenticationManager authenticationManager, JWTUtil jwtUtil) throws Exception {

        // Authentication filter for login 
        JWTAuthenticationFilter jwtAuthFilter=new JWTAuthenticationFilter(authenticationManager, jwtUtil);

        // Validation Filter for checking JWT in each request

        JWTValidationFilter jwtValidationFilter=new JWTValidationFilter(authenticationManager);

        // Refresh Filter for checking JWT in every request
        JWTRefreshFilter jwtRefreshFilter=new JWTRefreshFilter(authenticationManager, jwtUtil);

        http.authorizeHttpRequests( auth ->
            auth
            .requestMatchers("/api/user-register").permitAll()
            .requestMatchers("/api/users").hasRole("USER")
            .anyRequest().authenticated())
            .sessionManagement(session -> 
                session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
            .csrf( csrf -> csrf.disable())
            .addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class)
            .addFilterAfter(jwtValidationFilter, JWTAuthenticationFilter.class)
            .addFilterAfter(jwtRefreshFilter, JWTValidationFilter.class);
            
                
        return http.build();
    }

    @Bean
    AuthenticationManager authenticationManager() {
        return new ProviderManager(Arrays.asList(
                daoAuthenticationProvider(),
                jwtAuthenticationProvider()
        ));
    }

    




}
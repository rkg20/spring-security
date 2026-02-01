package com.conceptandcoding.Spring.Security.JWT.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.conceptandcoding.Spring.Security.JWT.entity.UserRegisterEntity;
import com.conceptandcoding.Spring.Security.JWT.service.UserRegisterEntityService;

@RestController
@RequestMapping("/api")
public class UserController {
    
    @Autowired
    private UserRegisterEntityService userService;

    @Autowired
    private PasswordEncoder passwordEncoder;
    



    @GetMapping("/user-test")
    public ResponseEntity<String> fetchTest(){
        return ResponseEntity.ok("Testing working correctly...");

        // InitializeUserDetailsBeanManagerConfigurer
    }

    
    

    @PostMapping("/user-register")
    public ResponseEntity<?> createUser(@RequestBody UserRegisterEntity userRegisterDetails){

        userRegisterDetails.setPassword(passwordEncoder.encode(userRegisterDetails.getPassword()));

        UserRegisterEntity createdUser=userService.createUser(userRegisterDetails);

        return new ResponseEntity<>(createdUser, HttpStatus.CREATED);
    }

    @PutMapping("/user-update")
    public ResponseEntity<UserRegisterEntity> updateUser(@RequestBody UserRegisterEntity userRegisterEntity){

        userRegisterEntity.setPassword(passwordEncoder.encode(userRegisterEntity.getPassword()));
        UserRegisterEntity updatedUser=userService.updateUser(userRegisterEntity);
        return new ResponseEntity<>(updatedUser, HttpStatus.OK);

    }

    @GetMapping("/users")
    public ResponseEntity<List<UserRegisterEntity>> getAllUsers(){

        List<UserRegisterEntity> users=userService.getAllUsers();
        return new ResponseEntity<>(users,HttpStatus.OK);
        
    }





}

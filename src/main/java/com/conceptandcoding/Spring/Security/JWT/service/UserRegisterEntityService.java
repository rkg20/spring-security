package com.conceptandcoding.Spring.Security.JWT.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.conceptandcoding.Spring.Security.JWT.entity.UserRegisterEntity;
import com.conceptandcoding.Spring.Security.JWT.repository.UserRegisterEntityRepository;

@Service
public class UserRegisterEntityService implements UserDetailsService{

    @Autowired
    private UserRegisterEntityRepository userRegisterEntityRepository;
    

    public UserRegisterEntity createUser(UserRegisterEntity userRegisterEntity) {
        return userRegisterEntityRepository.save(userRegisterEntity);
    }

    public UserRegisterEntity updateUser(UserRegisterEntity userRegisterEntity){

        UserRegisterEntity fetchUserRegisterEntity =userRegisterEntityRepository.findByUsername(userRegisterEntity.getUsername()).get();
        System.out.println(fetchUserRegisterEntity.toString());
        fetchUserRegisterEntity.setPassword(userRegisterEntity.getPassword());
        fetchUserRegisterEntity.setRole(userRegisterEntity.getRole());
        return userRegisterEntityRepository.save(fetchUserRegisterEntity);
    }

    public List<UserRegisterEntity> getAllUsers(){
        return userRegisterEntityRepository.findAll();
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return userRegisterEntityRepository.findByUsername(username).orElseThrow(() -> new UsernameNotFoundException("user not found"));


    }

}

package com.security.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.security.UserEntityRegister;
import com.security.UserLogin;
import com.security.UserRegisterRequest;
import com.security.repositories.UserRepository;

@Service
public class UserService {

    @Autowired
    UserRepository repository;

    public String UserRegister(UserRegisterRequest userRegisterRequest) {
        UserEntityRegister userEntity = new UserEntityRegister();
        userEntity.setEmail(userRegisterRequest.getEmail());
        userEntity.setFullName(userRegisterRequest.getFullName());
        userEntity.setPassword(userRegisterRequest.getPassword());
        userEntity.setContactNumber(userRegisterRequest.getContactNumber());

        repository.save(userEntity);
        return "User Register Successfull.. Please Login now";
    }

    public String LoginUser(UserLogin userlogin) {
        UserEntityRegister entity = repository.findByEmailAndPassword(userlogin.getEmail(), userlogin.getPassword());
        System.out.print(entity);
        return "User Login Successful";
    }
}

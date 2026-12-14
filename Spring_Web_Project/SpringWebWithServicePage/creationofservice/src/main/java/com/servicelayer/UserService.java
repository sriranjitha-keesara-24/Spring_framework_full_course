package com.servicelayer;

import org.springframework.stereotype.Service;

@Service
public class UserService {
    // We can get the values here
    public String UserRegisterDetails(UserRegisterRequest registerRequest) {
        // Receiving Data from the controller
        // Transfer the Data from Service to repository
        // Controller --> Service --> Repository

        System.out.print(registerRequest.getName());
        System.out.println(registerRequest.getEmail());
        System.out.print(registerRequest.getMobile());
        System.out.print(registerRequest.getPassword());
        return "User Registered Successful";
    }
}

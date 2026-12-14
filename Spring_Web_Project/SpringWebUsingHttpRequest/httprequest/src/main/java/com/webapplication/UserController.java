package com.webapplication;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/user")
public class UserController {

    @PostMapping("/register")
    public String getUserDetails(@RequestBody UserRegisterRequest request) {

        System.out.println(request.getName());
        System.out.println(request.getEmail());
        System.out.println(request.getMobile());

        return "User registered successfully!";
    }

    // Get the Single User Details

    @GetMapping("/getUser")
    public UserRegisterRequest getUserDetails() {
        UserRegisterRequest response = new UserRegisterRequest();
        response.setName("rahul");
        response.setEmail("rahul@gmail.com");
        response.setMobile("857648758");
        response.setPassword("rahul");

        return response;
    }

    // Get the All User Details

    @GetMapping("/getAllUser")
    public List<UserRegisterRequest> getAllUserDetails() {
        List<UserRegisterRequest> allUsers = new ArrayList<>();
        UserRegisterRequest user1 = new UserRegisterRequest();
        user1.setName("rahul");
        user1.setEmail("rahul@gmail.com");
        user1.setMobile("857648758");
        user1.setPassword("rahul");

        UserRegisterRequest user2 = new UserRegisterRequest();
        user2.setName("ranjitha");
        user2.setEmail("ranjitha@gmail.com");
        user2.setMobile("857648787398");
        user2.setPassword("ranjitha");

        allUsers.add(user1);
        allUsers.add(user2);

        return allUsers;
    }
}
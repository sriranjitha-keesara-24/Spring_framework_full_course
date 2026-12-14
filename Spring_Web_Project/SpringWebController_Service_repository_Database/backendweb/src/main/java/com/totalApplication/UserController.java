package com.totalApplication;

import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@RestController
@RequestMapping(path = "/user")
public class UserController {

    @Autowired
    UserService userService;

    @PostMapping(path = "/register")
    public String createUserDetails(@RequestBody UserRegisterRequest userRegisterRequest) {
        String respone = userService.createUserDetails(userRegisterRequest);
        return respone;
    }

    // Get the User Details

    @GetMapping(path = "/getUser")
    public UserRegisterResponse getUserDetails(@RequestParam("email") String email) {
        return userService.getUserDetails(email);
    }

    // Get All the User Details

    @GetMapping(path = "/getAllUser")
    public List<UserRegisterResponse> getAllUserDetails() {
        return userService.getAllUserDetails();
    }
}

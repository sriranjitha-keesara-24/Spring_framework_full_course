package com.servicelayer;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(path = "/user")
public class UserController {

    @Autowired
    UserService userService;

    @PostMapping(path = "/register")
    public String UserRegisterDetails(@RequestBody UserRegisterRequest registerRequest) {
        String ser_response = userService.UserRegisterDetails(registerRequest);
        return ser_response;
    }

    @GetMapping(path = "/getUser")
    public UserRegisterRequest getUserdetails() {
        UserRegisterRequest response = new UserRegisterRequest();
        response.setEmail("rahul");
        response.setMobile("368340984");
        response.setName("rahul");
        response.setPassword("rahul");
        return response;
    }
}

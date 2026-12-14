package com.security.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RestController;

import com.security.UserEntityRegister;
import com.security.UserLogin;
import com.security.UserRegisterRequest;
import com.security.jwtsecuirty.JwtSecurityUtil;
import com.security.services.UserService;

@RestController
public class UserController {

    @Autowired
    UserService userService;

    @Autowired
    JwtSecurityUtil jwtSecurityUtil;

    @PostMapping("/create/user")
    public String UserRegister(@RequestBody UserRegisterRequest userRegisterrequest) {
        String user1 = userService.UserRegister(userRegisterrequest);
        return user1;
    }

    @PostMapping("/login")
    public String LoginUser(@RequestBody UserLogin requestLogin) {
        String login = userService.LoginUser(requestLogin);
        return login;
    }

    @GetMapping("/get/token")
    public String createToken() {
        return jwtSecurityUtil.createJwtToken("rahul@gmail.com");
    }

    @GetMapping("/validate")
    public boolean validateToken(@RequestHeader("token") String token) {
        return jwtSecurityUtil.validateJwtToken("rahul@gmail.com", token);
    }

}

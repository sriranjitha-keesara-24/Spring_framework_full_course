package com.jwt_security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    UserSerice userSerice;

    @Autowired
    JwtSecurity_util jwtSecurity_util;

    @PostMapping("/register")
    public String createUserRegister(@RequestBody UserRegisterRequest userRegisterRequest) {
        return userSerice.createUserRegister(userRegisterRequest);
    }

    @PostMapping("/login")
    public String UserLogin(@RequestBody Login login) {
        return userSerice.UserLogin(login);
    }

    @GetMapping("/get/token")
    public String getToken() {
        return jwtSecurity_util.createSecurityToken("rahul@gmail.com");
    }

    @GetMapping("/validate")
    public boolean validateToken(@RequestHeader("token") String token) {
        return jwtSecurity_util.validateToken("rahul@gmail.com", token);
    }

}

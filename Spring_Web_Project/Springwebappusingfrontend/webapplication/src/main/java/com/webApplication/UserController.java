package com.webApplication;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {
    @PostMapping(path = "/register")
    public String RegisterUser() {
        return "Register Successfull";
    }

    @PostMapping(path = "/login")
    public String LoginUser() {
        return "Login User";
    }
}

package com.webapplication;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {
    @RequestMapping(method = RequestMethod.POST, path = "/login")
    public String UserLogin() {
        return "Login Successfully";
    }

    @RequestMapping(method = RequestMethod.POST, path = "/register")
    public String UserRegister() {
        return "Register Successfully";
    }

    @RequestMapping(method = RequestMethod.GET, path = "/dashboard")
    public String UserDashboard() {
        return "User Dashbaord";
    }

}

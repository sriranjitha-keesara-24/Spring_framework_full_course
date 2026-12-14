package com.webApplication;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import jakarta.servlet.http.HttpServletRequest;

@Controller
public class Login {

    @GetMapping("/login")
    public String UserLogin() {
        return "login";
    }

    @PostMapping("/loginCheck")
    public String ValidationOfUserDetails(Model model, HttpServletRequest request) {

        String name = request.getParameter("name");
        String password = request.getParameter("password");

        if ("rahul".equalsIgnoreCase(name) &&
                "rahul".equalsIgnoreCase(password)) {

            model.addAttribute("ValidationMessage", "Login Successful");

        } else {
            model.addAttribute("ValidationMessage", "Invalid Credentials");
        }

        return "Success";
    }
}
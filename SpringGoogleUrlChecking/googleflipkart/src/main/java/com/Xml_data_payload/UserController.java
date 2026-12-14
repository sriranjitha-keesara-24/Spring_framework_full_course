package com.Xml_data_payload;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {
    @PostMapping({ "/user", "/driver/user"})
    public String createUserData(@RequestBody UserData userData) {
        return "Data Saved Successfully : " + userData.getMailId();
    }

    @GetMapping(value = "/getUser/Details", produces = "application/xml")
    public String getUserDetails() {
        UserData user = new UserData();
        user.setMailId("rahul@gmail.com");
        user.setFullName("ranjitha");
        user.setMemoryGb("10gb");
        return "Get User Details : " + user.getMailId() + " " + user.getFullName() + " " + user.getMemoryGb();
    }
}

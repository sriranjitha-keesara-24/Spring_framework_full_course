package com.totalApplication;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    UserRepository userRepository;

    public String createUserDetails(UserRegisterRequest request) {
        User user1 = new User();
        user1.setEmail(request.getEmail());
        user1.setName(request.getName());
        user1.setMobile(request.getMobile());
        user1.setPassword(request.getPassword());

        userRepository.save(user1);
        return "Register Successful";

    }

    public UserRegisterResponse getUserDetails(String email) {

        User user1 = userRepository.findByEmail(email).orElse(null);
        if (user1 == null) {
            return null;
        }
        UserRegisterResponse response = new UserRegisterResponse();
        response.setEmail(user1.getEmail());
        response.setName(user1.getName());
        response.setMobile(user1.getMobile());
        return response;
    }

    public List<UserRegisterResponse> getAllUserDetails() {
        List<User> users = userRepository.findAll();

        return users.stream().map(user -> {

            UserRegisterResponse response = new UserRegisterResponse();

            response.setEmail(user.getEmail());
            response.setName(user.getName());
            response.setMobile(user.getMobile());
            response.setPassword(user.getPassword());

            return response;

        }).collect(Collectors.toList());

    }
}

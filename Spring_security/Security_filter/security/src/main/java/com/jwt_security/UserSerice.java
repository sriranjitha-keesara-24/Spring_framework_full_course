package com.jwt_security;

import java.util.Collections;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class UserSerice implements UserDetailsService {
    @Autowired
    UserRepository userRepository;

    public String createUserRegister(UserRegisterRequest userRegisterRequest) {
        EntityRegister entity = new EntityRegister();
        entity.setEmail(userRegisterRequest.getEmail());
        entity.setUserName(userRegisterRequest.getUserName());
        entity.setPassword(userRegisterRequest.getPassword());
        entity.setContactNumber(userRegisterRequest.getContactNumber());
        userRepository.save(entity);
        return "User registered successfully";
    }

    public String UserLogin(Login login) {
        EntityRegister user = userRepository.findByEmailAndPassword(login.getEmail(), login.getPassword());
        if (user != null) {
            return "Login successful";
        }
        return "Invalid email or password";
    }

    @Override
    public UserDetails loadUserByUsername(String emailId)
            throws UsernameNotFoundException {

        Optional<EntityRegister> user = userRepository.findById(emailId);

        EntityRegister userEntity = user.orElseThrow(
                () -> new UsernameNotFoundException("EmailId Not Found"));

        return User.withUsername(userEntity.getEmail())
                .password(userEntity.getPassword())
                .authorities(Collections.emptyList())
                .build();
    }

}

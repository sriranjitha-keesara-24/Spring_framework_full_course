package com.security.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.security.UserEntityRegister;

@Repository
public interface UserRepository extends JpaRepository<UserEntityRegister, String> {
    UserEntityRegister findByEmailAndPassword(String email, String password);
}

package com.jwt_security;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<EntityRegister, String> {
    
    // Find the email and password form the Database
    EntityRegister findByEmailAndPassword(String email, String password);
}

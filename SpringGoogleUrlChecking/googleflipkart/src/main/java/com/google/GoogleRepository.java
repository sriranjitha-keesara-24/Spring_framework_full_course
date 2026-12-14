package com.google;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface GoogleRepository extends JpaRepository<GoogleRepository, String> {

}

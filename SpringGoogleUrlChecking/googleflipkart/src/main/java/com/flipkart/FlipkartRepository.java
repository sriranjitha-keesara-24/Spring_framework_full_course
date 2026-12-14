package com.flipkart;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FlipkartRepository extends JpaRepository<FlipkartResponse, String> {

}

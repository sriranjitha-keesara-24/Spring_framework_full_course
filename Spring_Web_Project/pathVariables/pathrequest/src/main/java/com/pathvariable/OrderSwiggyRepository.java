package com.pathvariable;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderSwiggyRepository extends JpaRepository<SwiggyOrders, String> {
    Optional<SwiggyOrders> findByEmailId(String emailId);

    List<SwiggyOrders> findByEmailIdAndOrderStatus(String emailId, String orderStatus);
}

package org.example.herotopia.repository;

import org.example.herotopia.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {
    List<Order> findByBuyer_UserId(Long buyerId);

}

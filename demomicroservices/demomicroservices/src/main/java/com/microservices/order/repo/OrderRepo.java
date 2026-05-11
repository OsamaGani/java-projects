package com.microservices.order.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.microservices.order.model.Order;

@Repository
public interface OrderRepo extends JpaRepository<Order, Long> {

}

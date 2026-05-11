package com.microservices.payment.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.microservices.payment.model.Payment;

@Repository
public interface PaymentRepo extends JpaRepository<Payment, Long>  {

}

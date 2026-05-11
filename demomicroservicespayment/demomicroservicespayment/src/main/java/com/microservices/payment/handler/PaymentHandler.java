package com.microservices.payment.handler;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.microservices.payment.model.Payment;
import com.microservices.payment.service.PaymentService;

@RestController
@RequestMapping("/payment")
public class PaymentHandler {

	@Autowired
	private PaymentService paymentService;

	@PostMapping("/pay")
	public ResponseEntity<?> paymentPost(@RequestBody Payment payment) {
		Payment order_Payment = paymentService.order_Payment(payment);
		return new ResponseEntity<>(order_Payment,HttpStatus.CREATED);
	}

}

package com.microservices.payment.service;

import java.util.Random;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.microservices.payment.model.Payment;
import com.microservices.payment.repo.PaymentRepo;

@Service
public class PaymentService {

	private PaymentRepo paymentRepo;

	public PaymentService(PaymentRepo paymentRepo) {
		this.paymentRepo = paymentRepo;
	}

	public Payment order_Payment(Payment payment) {
		Payment pay = new Payment();
		pay.setPaymentOrderAmount(payment.getPaymentOrderAmount());
		pay.setPaymentTransactionId(this.paymentTransactionId());
		pay.setOrder_TransactionId(payment.getOrder_TransactionId());
		pay.setPaymentStatus(this.status());
		
		Payment save = paymentRepo.save(pay);
		return save;
	}

	private String status() {
		boolean status = new Random().nextBoolean();
		if (status) {
			return "success";
		} else {
			return "failed";
		}
	}

	private String paymentTransactionId() {
		String transactionId = UUID.randomUUID().toString();

		return transactionId;
	}

}

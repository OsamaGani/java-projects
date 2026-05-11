package com.microservices.order.payload;

import org.springframework.stereotype.Component;

import com.microservices.order.model.Order;
import com.microservices.order.model.Payment;

@Component
public class TransactionRequest {

	private Order order;
	private Payment payment;
	public Order getOrder() {
		return order;
	}
	public void setOrder(Order order) {
		this.order = order;
	}
	public Payment getPayment() {
		return payment;
	}
	public void setPayment(Payment payment) {
		this.payment = payment;
	}
	@Override
	public String toString() {
		return "TransactionRequest [order=" + order + ", payment=" + payment + "]";
	}
	
	
	
}

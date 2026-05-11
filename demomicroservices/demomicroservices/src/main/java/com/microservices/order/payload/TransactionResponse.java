package com.microservices.order.payload;

import org.springframework.stereotype.Component;

import com.microservices.order.model.Order;

@Component
public class TransactionResponse {

	private Order order;
	private String paymentTransactionId;
	private String paymentStatus;

	public Order getOrder() {
		return order;
	}

	public void setOrder(Order order) {
		this.order = order;
	}

	public String getPaymentTransactionId() {
		return paymentTransactionId;
	}

	public void setPaymentTransactionId(String paymentTransactionId) {
		this.paymentTransactionId = paymentTransactionId;
	}

	public String getPaymentStatus() {
		return paymentStatus;
	}

	public void setPaymentStatus(String paymentStatus) {
		this.paymentStatus = paymentStatus;
	}

	@Override
	public String toString() {
		return "TransactionResponse [order=" + order + ", paymentTransactionId=" + paymentTransactionId
				+ ", paymentStatus=" + paymentStatus + "]";
	}

}

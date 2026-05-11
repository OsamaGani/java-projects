package com.microservices.order.model;

import org.springframework.stereotype.Component;

import jakarta.persistence.Column;

@Component
public class Payment {

	private long payment_Id;
	private String paymentTransactionId;
	private String order_TransactionId;
	private float paymentOrderAmount;
	private String paymentStatus;

	public long getPayment_Id() {
		return payment_Id;
	}

	public void setPayment_Id(long payment_Id) {
		this.payment_Id = payment_Id;
	}

	public String getPaymentTransactionId() {
		return paymentTransactionId;
	}

	public void setPaymentTransactionId(String paymentTransactionId) {
		this.paymentTransactionId = paymentTransactionId;
	}

	public String getOrder_TransactionId() {
		return order_TransactionId;
	}

	public void setOrder_TransactionId(String order_TransactionId) {
		this.order_TransactionId = order_TransactionId;
	}

	public float getPaymentOrderAmount() {
		return paymentOrderAmount;
	}

	public void setPaymentOrderAmount(float paymentOrderAmount) {
		this.paymentOrderAmount = paymentOrderAmount;
	}

	public String getPaymentStatus() {
		return paymentStatus;
	}

	public void setPaymentStatus(String paymentStatus) {
		this.paymentStatus = paymentStatus;
	}

	@Override
	public String toString() {
		return "Payment [payment_Id=" + payment_Id + ", paymentTransactionId=" + paymentTransactionId
				+ ", order_TransactionId=" + order_TransactionId + ", paymentOrderAmount=" + paymentOrderAmount
				+ ", paymentStatus=" + paymentStatus + "]";
	}

}

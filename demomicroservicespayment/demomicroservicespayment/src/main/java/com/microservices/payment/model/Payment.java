package com.microservices.payment.model;

import java.io.Serializable;
import java.util.jar.Attributes.Name;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "payment_details")
public class Payment implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "payment_id", nullable = false)
	private long payment_Id;
	@Column(name = "payment_transaction_id", nullable = false)
	private String paymentTransactionId;
	@Column(name = "order_transactionId")
	private String order_TransactionId;
	@Column(name = "order_amount")
	private float paymentOrderAmount;
	@Column(name = "payment_status")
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

	public Payment() {
		super();
	}

	@Override
	public String toString() {
		return "Payment [payment_Id=" + payment_Id + ", paymentTransactionId=" + paymentTransactionId
				+ ", order_TransactionId=" + order_TransactionId + ", paymentOrderAmount=" + paymentOrderAmount
				+ ", paymentStatus=" + paymentStatus + "]";
	}

	

}

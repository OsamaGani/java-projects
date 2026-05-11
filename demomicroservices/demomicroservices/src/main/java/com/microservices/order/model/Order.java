package com.microservices.order.model;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "order_details")
public class Order implements Serializable {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long orderId;

	@Column(name = "" + "order_transactionId")
	private String order_TransactionId;

	@Column(name = "order_name", nullable = false)
	private String oderName;
	@Column(name = "order_quantity", nullable = false)
	private String orderQnt;
	@Column(name = "order_amount", nullable = false)
	private float orderAmount;
	private String date;
	private String flag;

	public long getOrderId() {
		return orderId;
	}

	public void setOrderId(long orderId) {
		this.orderId = orderId;
	}

	public String getOderName() {
		return oderName;
	}

	public void setOderName(String oderName) {
		this.oderName = oderName;
	}

	public String getOrder_TransactionId() {
		return order_TransactionId;
	}

	public void setOrder_TransactionId(String order_TransactionId) {
		this.order_TransactionId = order_TransactionId;
	}

	public String getDate() {
		return date;
	}

	public void setDate(String date) {
		this.date = date;
	}

	public String getOrderQnt() {
		return orderQnt;
	}

	public void setOrderQnt(String orderQnt) {
		this.orderQnt = orderQnt;
	}

	public float getOrderAmount() {
		return orderAmount;
	}

	public void setOrderAmount(float orderAmount) {
		this.orderAmount = orderAmount;
	}

	public String getFlag() {
		return flag;
	}

	public void setFlag(String flag) {
		this.flag = flag;
	}

	public Order() {
		super();
		// TODO Auto-generated constructor stub
	}

	@Override
	public String toString() {
		return "Order [orderId=" + orderId + ", order_TransactionId=" + order_TransactionId + ", oderName=" + oderName
				+ ", orderQnt=" + orderQnt + ", orderAmount=" + orderAmount + ", date=" + date + ", flag=" + flag + "]";
	}

	

}

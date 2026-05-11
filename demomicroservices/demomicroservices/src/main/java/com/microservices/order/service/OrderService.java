package com.microservices.order.service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.concurrent.CompletableFuture;

import javax.management.RuntimeErrorException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import com.microservices.order.model.Order;
import com.microservices.order.model.Payment;
import com.microservices.order.payload.TransactionRequest;
import com.microservices.order.payload.TransactionResponse;
import com.microservices.order.repo.OrderRepo;

import io.netty.util.concurrent.CompleteFuture;

@Service
public class OrderService {

	@Autowired
	private OrderRepo orderRepo;

	@Autowired
	private WebClient webClient;

	public TransactionResponse order_Response(TransactionRequest transactionRequest) throws InterruptedException {
		if (transactionRequest != null) {
			Order order = transactionRequest.getOrder();
			DateTimeFormatter ofPattern = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
			LocalDateTime now = LocalDateTime.now();
			String format = now.format(ofPattern);
			order.setDate(format);
			Payment payment = transactionRequest.getPayment();
			Payment pay = new Payment();
			pay.setOrder_TransactionId(order.getOrder_TransactionId());
			pay.setPaymentOrderAmount(order.getOrderAmount());

			Payment block = webClient.post().uri("http://localhost:8081/payment/pay").bodyValue(pay).retrieve()
					.bodyToMono(Payment.class).block();

			if (block.getPaymentStatus().equalsIgnoreCase("success")) {
				order.setFlag("s");
				CompletableFuture.allOf(comp(), comp1()).join();
			} else if (block.getPaymentStatus().equalsIgnoreCase("failed")) {
				order.setFlag("f");
			}

			orderRepo.save(order);
			TransactionResponse transactionResponse = new TransactionResponse();
			transactionResponse.setOrder(order);
			transactionResponse.setPaymentStatus(block.getPaymentStatus());
			transactionResponse.setPaymentTransactionId(block.getPaymentTransactionId());

			return transactionResponse;
		} else {
			throw new RuntimeErrorException(null, "TransactionRequest Not Found");

		}

	}

	public String packing() throws InterruptedException {
		Thread.sleep(5000);
		System.out.println("packing");
		return "";
	}

	public String delivery() throws InterruptedException {
		Thread.sleep(6000);
		System.out.println("`delivery");
		return "";
	}

	public CompletableFuture<String> comp() {
		return CompletableFuture.supplyAsync(() -> {
			try {
				packing();
			} catch (InterruptedException e) {
				Thread.currentThread().interrupt(); 
				e.printStackTrace();
				return "packing interrupted"; 
			}
			return "packing done"; 
		});
	}

	public CompletableFuture<String> comp1() {
		return CompletableFuture.supplyAsync(() -> {
			try {
				delivery();
			} catch (InterruptedException e) {
				Thread.currentThread().interrupt(); 
				e.printStackTrace();
				return "packing interrupted"; 
			}
			return "packing done"; 
		});
	}

}

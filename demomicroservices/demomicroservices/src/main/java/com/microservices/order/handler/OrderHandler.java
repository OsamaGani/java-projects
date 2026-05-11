package com.microservices.order.handler;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.microservices.order.payload.TransactionRequest;
import com.microservices.order.payload.TransactionResponse;
import com.microservices.order.service.OrderService;

@RestController
@RequestMapping("/order")
public class OrderHandler {
	
	@Autowired
	private OrderService orderService;

	@PostMapping("/transorder")
	public ResponseEntity<?> oder(@RequestBody TransactionRequest transactionRequest) throws InterruptedException
	{
		TransactionResponse order_Response = this.orderService.order_Response(transactionRequest);
		return new ResponseEntity<>(order_Response,HttpStatus.CREATED);
	}
	
	
}

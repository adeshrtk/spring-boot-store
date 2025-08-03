package com.springboottut.spring_boot_store;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class SpringBootStoreApplication {

	public static void main(String[] args) {
		ApplicationContext context =  SpringApplication.run(SpringBootStoreApplication.class, args);
		var orderService = context.getBean(OrderService.class);
		orderService.placeOrder();
		
		
//		var orderService = new OrderService(new StripePaymentService());
//		orderService.placeOrder();
//		
//		var orderService1 = new OrderService(new PayPayPaymentService());
//		orderService1.placeOrder();
	}

}

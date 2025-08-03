package com.springboottut.spring_boot_store;

import org.springframework.stereotype.Service;

@Service
public class PayPayPaymentService implements PaymentService {

	@Override
	public void processPayment(double amount) {
		System.out.println("PAYPAL");
		System.out.println("Amount: " + amount + " paid");		
	}

}

package com.payment.demo.payment;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Application implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(Application.class, args);
	}
	private final paymentService paymentService;

	public Application( paymentService paymentService) {
		this.paymentService = paymentService;
	}
//	@Autowired

//	private rezorpay paymentService=new rezorpay();
	@Override
	public void run(String... args) throws Exception {

		String payment= paymentService.pay();
		System.out.println("Payment done :"+payment);


	}



}

package com.example.Ekart_Order;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@EnableDiscoveryClient
@SpringBootApplication
public class EkartOrderApplication {

	public static void main(String[] args) {
		SpringApplication.run(EkartOrderApplication.class, args);
	}

}

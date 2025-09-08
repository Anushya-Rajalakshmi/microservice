package com.example.Ekart_Product;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@EnableDiscoveryClient
@SpringBootApplication
public class EkartProductApplication {

	public static void main(String[] args) {
		SpringApplication.run(EkartProductApplication.class, args);
	}

}

package com.example.Ekart_API_gateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@EnableDiscoveryClient
@SpringBootApplication
public class EkartApiGatewayApplication {

	public static void main(String[] args) {
		SpringApplication.run(EkartApiGatewayApplication.class, args);
	}

}

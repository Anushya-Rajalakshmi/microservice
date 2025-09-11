package com.example.Real_Book;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class RealBookApplication {

	public static void main(String[] args) {
		SpringApplication.run(RealBookApplication.class, args);
	}

}

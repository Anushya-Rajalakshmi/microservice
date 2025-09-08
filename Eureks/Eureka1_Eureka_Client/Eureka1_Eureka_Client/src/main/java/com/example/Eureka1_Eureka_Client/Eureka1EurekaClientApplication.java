package com.example.Eureka1_Eureka_Client;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class Eureka1EurekaClientApplication {

	public static void main(String[] args) {
		SpringApplication.run(Eureka1EurekaClientApplication.class, args);
	}

}

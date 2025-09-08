package com.example.FullProjectApi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class FullProjectApiApplication {

	public static void main(String[] args) {
		SpringApplication.run(FullProjectApiApplication.class, args);
	}

}

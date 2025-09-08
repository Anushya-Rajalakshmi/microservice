package com.example.FullProjectDIneIn;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class FullProjectDIneInApplication {

	public static void main(String[] args) {
		SpringApplication.run(FullProjectDIneInApplication.class, args);
	}

}

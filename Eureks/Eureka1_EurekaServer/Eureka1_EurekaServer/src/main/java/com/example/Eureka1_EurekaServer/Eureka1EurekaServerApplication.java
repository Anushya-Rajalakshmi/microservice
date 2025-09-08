package com.example.Eureka1_EurekaServer;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@SpringBootApplication
@EnableEurekaServer
public class Eureka1EurekaServerApplication {

	public static void main(String[] args) {
		SpringApplication.run(Eureka1EurekaServerApplication.class, args);
	}

}

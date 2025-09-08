package com.example.FullProjectEureka;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@SpringBootApplication
@EnableEurekaServer
public class FullProjectEurekaApplication {

	public static void main(String[] args) {
		SpringApplication.run(FullProjectEurekaApplication.class, args);
	}

}

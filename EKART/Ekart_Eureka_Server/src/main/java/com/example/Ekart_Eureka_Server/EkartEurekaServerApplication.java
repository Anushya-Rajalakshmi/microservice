package com.example.Ekart_Eureka_Server;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@EnableEurekaServer
@SpringBootApplication
public class EkartEurekaServerApplication {

	public static void main(String[] args) {
		SpringApplication.run(EkartEurekaServerApplication.class, args);
	}

}

package com.example.microservice_api_User;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class MicroserviceApiUserApplication {

	public static void main(String[] args) {
		SpringApplication.run(MicroserviceApiUserApplication.class, args);
	}

}

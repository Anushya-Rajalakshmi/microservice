package com.example.microservice_api_User;


import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(name = "microservice-api-product",url = "http://localhost:8082")
public interface ProductClient {
    @GetMapping("/product/greet")
    String getProductGreeting();
}

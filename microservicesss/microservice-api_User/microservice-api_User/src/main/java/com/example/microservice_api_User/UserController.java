package com.example.microservice_api_User;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    ProductClient productClient;

    @GetMapping("/greet")
    public String greet(){
        String productMsg = productClient.getProductGreeting();
        return "hello from user,also "+ productMsg;
    }
}

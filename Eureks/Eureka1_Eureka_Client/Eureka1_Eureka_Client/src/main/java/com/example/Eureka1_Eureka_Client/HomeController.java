package com.example.Eureka1_Eureka_Client;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @GetMapping("/client")
    public String greet(){
        return "WELCOME CLIENT...!";
    }
}

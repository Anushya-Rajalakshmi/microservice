package com.example.FullProjectFoodApp.controller;


import com.example.FullProjectFoodApp.model.Orderssss;
import com.example.FullProjectFoodApp.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.w3c.dom.stylesheets.LinkStyle;

import java.util.List;

@RestController
@RequestMapping("/app")
public class OrderController {

    @Autowired
    OrderService orderService;

    @GetMapping
    public List<Orderssss> getAllOrder(){
        return orderService.getAllOrder();
    }

    @PostMapping
    public Orderssss createOrder(@RequestBody Orderssss orderssss){
        return orderService.createOrder(orderssss);
    }
}

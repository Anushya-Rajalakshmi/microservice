package com.example.Ekart_Order.controller;

import com.example.Ekart_Order.model.Orderss;
import com.example.Ekart_Order.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.core.Authentication;


import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/order")
public class OrderController {

    @Autowired
    OrderService orderService;

    @GetMapping
    public List<Orderss> getAllOrder(Authentication authentication){
        String username = authentication.getName();
        return orderService.getALlOrder();
    }

    @GetMapping("/{orderid}")
    public Optional<Orderss> getOrderById(@PathVariable("orderid") int orderid,Authentication authentication) {
        String username = authentication.getName();
        return orderService.getOrderById(orderid);
    }

    @PostMapping
    public Orderss createOrder(@RequestBody Orderss orderss,Authentication authentication){
        String username = authentication.getName();
        return orderService.createOrder(orderss);
    }

    @PutMapping("/{orderid}")
    public Orderss updateOrder(@RequestBody Orderss orderss, @PathVariable("orderid") int orderid,Authentication authentication){
        String username = authentication.getName();
        return orderService.updateOrder(orderss,orderid);
    }

    @DeleteMapping("/{orderid}")
    public void delOrderById(@PathVariable("orderid") int orderid,Authentication authentication){
        String username = authentication.getName();
        orderService.delOrderById(orderid);
    }
}

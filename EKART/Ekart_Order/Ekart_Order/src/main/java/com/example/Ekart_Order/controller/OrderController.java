package com.example.Ekart_Order.controller;

import com.example.Ekart_Order.model.Orderss;
import com.example.Ekart_Order.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;


import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/order")
public class OrderController {

    @Autowired
    OrderService orderService;

    @GetMapping
    public List<Orderss> getAllOrder(){
        return orderService.getALlOrder();
    }

    @GetMapping("/{orderid}")
    public Optional<Orderss> getOrderById(@PathVariable("orderid") int orderid) {
        return orderService.getOrderById(orderid);
    }

    @PostMapping
    public Orderss createOrder(@RequestBody Orderss orderss){
        return orderService.createOrder(orderss);
    }

    @DeleteMapping("/{orderid}")
    public void delOrderById(@PathVariable("orderid") int orderid){
        orderService.delOrderById(orderid);
    }
}

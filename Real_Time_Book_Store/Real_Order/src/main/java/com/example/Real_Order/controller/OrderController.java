package com.example.Real_Order.controller;

import com.example.Real_Order.model.Ordersss;
import com.example.Real_Order.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/order")
public class OrderController {

    @Autowired
    OrderService orderService;

    @GetMapping("/all")
    public List<Ordersss> getAllOrders(){
        return orderService.getAllOrders();
    }

    @GetMapping("/{orderid}")
    public Optional<Ordersss> getOrderById(@PathVariable("orderid") int orderid){
        return orderService.getOrderById(orderid);
    }

    @PostMapping("/add")
    public Ordersss createOrder(@RequestBody Ordersss ordersss){
        return orderService.createOrder(ordersss);
    }

    @DeleteMapping("/{orderid}")
    public String deleteOrders(@PathVariable("orderid") int orderid){
        orderService.deleteOrder(orderid);
        return "Order deleted";
    }
}

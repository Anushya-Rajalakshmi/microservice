package com.example.FullProjectFoodApp.service;

import com.example.FullProjectFoodApp.dao.OrderRepo;
import com.example.FullProjectFoodApp.model.Orderssss;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class OrderService {

    @Autowired
    OrderRepo orderRepo;

    public List<Orderssss> getAllOrder() {
        return orderRepo.findAll();
    }

    public Orderssss createOrder(Orderssss orderssss) {
        return orderRepo.save(orderssss);
    }
}

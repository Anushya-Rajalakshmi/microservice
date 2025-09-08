package com.example.Ekart_Order.dao;

import com.example.Ekart_Order.model.Orderss;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderRepo extends JpaRepository<Orderss,Integer> {
}

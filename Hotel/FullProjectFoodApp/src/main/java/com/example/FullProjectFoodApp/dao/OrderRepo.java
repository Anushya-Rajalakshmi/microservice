package com.example.FullProjectFoodApp.dao;

import com.example.FullProjectFoodApp.model.Orderssss;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderRepo extends JpaRepository<Orderssss,Integer> {
}

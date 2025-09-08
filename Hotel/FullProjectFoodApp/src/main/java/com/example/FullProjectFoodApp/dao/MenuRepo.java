package com.example.FullProjectFoodApp.dao;

import com.example.FullProjectFoodApp.model.Menu;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MenuRepo extends JpaRepository<Menu,Integer> {
}

package com.example.Ekart_User.dao;


import com.example.Ekart_User.model.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepo extends JpaRepository<Users,Integer> {
    Users getUserByUsername(String username);

//    boolean findUserByUsername(String username);
}

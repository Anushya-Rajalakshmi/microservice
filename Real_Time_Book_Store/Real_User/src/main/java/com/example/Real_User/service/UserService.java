//package com.example.Real_User.service;
//
//import com.example.Real_User.dao.UserRepo;
//import com.example.Real_User.model.Users;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//
//import java.util.List;
//import java.util.Optional;
//
//@Service
//public class UserService {
//
//    @Autowired
//    UserRepo userRepo;
//
//    public List<Users> getAllUser() {
//        return userRepo.findAll();
//    }
//
//    public Optional<Users> getUserById(int userid) {
//        return userRepo.findById(userid);
//    }
//
//    public void createUser(Users users) {
//        userRepo.save(users);
//    }
//
//    public void updateUser(int userid, Users users) {
//        Users found= userRepo.findById(userid).orElse(null);
//        if(found==null) {
//            System.out.println("User Not found");
//            return;
//        }
//        found.setUsername(users.getUsername());
//        found.setEmail(users.getEmail());
//        found.setPhoneNo(users.getPhoneNo());
//
//        userRepo.save(found);
//    }
//
//    public void deleteUser(int userid) {
//        userRepo.deleteById(userid);
//    }
//}

//package com.example.Real_User.controller;
//
//import com.example.Real_User.model.Users;
//import com.example.Real_User.service.UserService;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//import java.util.Optional;
//
//@RestController
//@RequestMapping("/users")
//public class UserController {
//
//    @Autowired
//    UserService userService;
//
//    @GetMapping("/all")
//    public List<Users> getAllUser(){
//        return userService.getAllUser();
//    }
//
//    @GetMapping("/{userid}")
//    public Optional<Users> getUserById(@PathVariable("userid") int userid){
//        return userService.getUserById(userid);
//    }
//
//    @PostMapping("/add")
//    public String createUser(@RequestBody Users users){
//        userService.createUser(users);
//        return "User added";
//    }
//
//    @PutMapping("/update/{userid}")
//    public String updateUser(@PathVariable("userid") int userid,@RequestBody Users users){
//        userService.updateUser(userid,users);
//        return "User Detail Updated";
//    }
//
//    @DeleteMapping("/delete/{userid}")
//    public String deleteUser(@PathVariable("userid") int userid){
//        userService.deleteUser(userid);
//        return "User deleted";
//    }
//}

//package com.example.Real_Cart.client;
//
//import org.springframework.cloud.openfeign.FeignClient;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.PathVariable;
//
//
//@FeignClient(name = "User-client",url = "http://localhost:8091")
//public interface UserClient {
//
//    @GetMapping("/{userid}")
//    UserResponse getUserById(@PathVariable("userid") int userid);
//
//    class UserResponse{
//
//        private int userid;
//        private String username;
//
//
//        public int getUserid() {return userid;}
//
//        public void setUserid(int userid) {this.userid = userid;}
//
//        public String getUsername() {return username;}
//
//        public void setUsername(String username) {this.username = username;}
//    }
//}

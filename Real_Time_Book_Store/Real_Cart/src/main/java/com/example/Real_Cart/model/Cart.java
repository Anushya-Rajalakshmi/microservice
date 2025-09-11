package com.example.Real_Cart.model;


import com.example.Real_Cart.client.BookClient;
//import com.example.Real_Cart.client.UserClient;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Cart {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int cartid;
    private int bookid;
    private int userid;
    private int quantity;
    private int totalprice;

    @Transient
    private BookClient.BookResponse bookDetail;

//    @Transient
//    private UserClient.UserResponse userDetail;

//            "bookid": 101,
//            "userid": 1001,
//            "quantity": 2
}

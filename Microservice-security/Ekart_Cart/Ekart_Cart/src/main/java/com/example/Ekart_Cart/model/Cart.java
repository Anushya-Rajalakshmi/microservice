package com.example.Ekart_Cart.model;


import com.example.Ekart_Cart.dto.Product;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Cart {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int cartid;
    private int productid;
    private int quantity;
    private int totalprice;

    @Transient
    private Product product;

}

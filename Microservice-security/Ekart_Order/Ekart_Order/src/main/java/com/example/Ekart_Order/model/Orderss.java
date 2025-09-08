package com.example.Ekart_Order.model;


import jakarta.persistence.*;
import lombok.Data;

import java.util.Date;

@Entity
@Data
public class Orderss {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int orderid;
    private int userid;
    private String username;
    private int cartid;
    private int totalprice;

    @Temporal(TemporalType.DATE)
    private Date date;

    @PrePersist
    protected void onCreate() {
        date = new Date();  // current system date & time
    }
}

package com.example.Real_Order.model;


import com.example.Real_Order.client.UserClient;
import jakarta.persistence.*;
import lombok.Data;

import java.util.Date;

@Entity
@Data
public class Ordersss {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int orderid;
    private int cartid;
    private String status;

    @Temporal(TemporalType.DATE)
    private Date date;

    @PrePersist
    protected void onCreate() {
        date = new Date();
    }

    @Transient
    private UserClient.CartResponse cartDetail;
}

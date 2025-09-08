package com.example.FullProjectDIneIn.model;


import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Ordersss {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int orderId;
    private String ordername;

    @JsonIgnore
    @OneToOne
    @JoinColumn(name = "reserveId")
    private Reservation reservation;
}

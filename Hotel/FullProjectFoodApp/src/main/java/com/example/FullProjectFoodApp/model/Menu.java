package com.example.FullProjectFoodApp.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Menu {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int menuId;
    private String dishname;
    private int price;

    @JsonIgnore
    @ManyToOne
    @JoinColumn(name = "orderid")
    private Orderssss orderssss;
}

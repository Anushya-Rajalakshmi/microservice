package com.example.FullProjectFoodApp.model;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Entity
@Data
public class Orderssss {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int orderid;
    private String custName;

    @OneToMany(mappedBy = "orderssss",cascade = CascadeType.ALL)
    private List<Menu> menu;
}

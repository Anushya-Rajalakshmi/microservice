package com.example.FullProjectDIneIn.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Reservation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int reserveId;
    private int tableno;
    private int totalPerson;

    @OneToOne(mappedBy = "reservation",cascade = CascadeType.ALL)
    private Ordersss ordersss;

}

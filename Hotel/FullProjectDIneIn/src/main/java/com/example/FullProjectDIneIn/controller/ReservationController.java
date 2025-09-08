package com.example.FullProjectDIneIn.controller;

import com.example.FullProjectDIneIn.model.Reservation;
import com.example.FullProjectDIneIn.service.ReserveService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/dinein")
public class ReservationController {

    @Autowired
    ReserveService reserveService;

    @GetMapping
    public List<Reservation> getAllReservation(){
        return reserveService.getAllReserve();
    }

    @PostMapping
    public Reservation createReservastion(@RequestBody Reservation r){
        return reserveService.createReservation(r);
    }
}

package com.example.FullProjectDIneIn.service;

import com.example.FullProjectDIneIn.model.Reservation;
import com.example.FullProjectDIneIn.repository.ReserveRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class ReserveService {

    @Autowired
    ReserveRepo reserveRepo;

    public List<Reservation> getAllReserve() {
        return reserveRepo.findAll();
    }

    public Reservation createReservation(Reservation r) {
        if(r.getOrdersss()!=null){
            r.getOrdersss().setReservation(r);
        }
        return reserveRepo.save(r);
    }
}

package com.example.FullProjectDIneIn.repository;

import com.example.FullProjectDIneIn.model.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ReserveRepo extends JpaRepository<Reservation,Integer> {
}

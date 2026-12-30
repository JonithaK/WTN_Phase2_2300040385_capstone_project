package com.example.vschile.rental.repository;
import com.example.vschile.rental.model.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
public interface BookingRepository extends JpaRepository<Booking,Long>{}

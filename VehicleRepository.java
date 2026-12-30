package com.example.vschile.rental.repository;
import com.example.vschile.rental.model.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;
public interface VehicleRepository extends JpaRepository<Vehicle,Long>{}

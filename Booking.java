package com.example.vschile.rental.model;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
@Entity @Data @NoArgsConstructor @AllArgsConstructor
public class Booking {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 private Long vehicleId; private String customerName; private String email;
 private LocalDate fromDate; private LocalDate toDate; private double totalPrice;
 private String status="CONFIRMED";
}

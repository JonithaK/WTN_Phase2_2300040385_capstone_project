package com.example.vschile.rental.model;
import jakarta.persistence.*;
import lombok.*;
@Entity @Data @NoArgsConstructor @AllArgsConstructor
public class Vehicle {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 private String name; private String type; private String numberPlate;
 private double pricePerDay; private boolean available=true; private String location;
 public Vehicle(String n,String t,String p,double pr,String l){name=n;type=t;numberPlate=p;pricePerDay=pr;location=l;}
}

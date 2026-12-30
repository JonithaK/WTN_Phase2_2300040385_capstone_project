package com.example.vschile.rental.controller;
import com.example.vschile.rental.model.Booking;
import com.example.vschile.rental.repository.BookingRepository;
import org.springframework.web.bind.annotation.*;
import java.time.temporal.ChronoUnit;
import java.util.List;
@RestController @RequestMapping("/api/bookings") @CrossOrigin("*")
public class BookingController {
 private final BookingRepository repo;
 public BookingController(BookingRepository r){repo=r;}
 @GetMapping public List<Booking> getAll(){return repo.findAll();}
 @PostMapping public Booking book(@RequestBody Booking b){
  long days=ChronoUnit.DAYS.between(b.getFromDate(),b.getToDate());
  b.setTotalPrice((days<=0?1:days)*1500); return repo.save(b);
 }
 @DeleteMapping("/{id}") public void cancel(@PathVariable Long id){repo.deleteById(id);}
}

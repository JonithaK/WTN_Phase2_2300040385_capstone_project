package com.example.vschile.rental.controller;
import com.example.vschile.rental.model.Vehicle;
import com.example.vschile.rental.repository.VehicleRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController @RequestMapping("/api/vehicles") @CrossOrigin("*")
public class VehicleController {
 private final VehicleRepository repo;
 public VehicleController(VehicleRepository r){repo=r;}
 @GetMapping public List<Vehicle> getAll(){return repo.findAll();}
 @PostMapping public Vehicle add(@RequestBody Vehicle v){return repo.save(v);}
 @PutMapping("/{id}") public Vehicle update(@PathVariable Long id,@RequestBody Vehicle v){v.setId(id);return repo.save(v);}
 @DeleteMapping("/{id}") public void delete(@PathVariable Long id){repo.deleteById(id);}
}

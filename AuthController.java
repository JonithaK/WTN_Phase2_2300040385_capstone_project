package com.example.vschile.rental.controller;
import com.example.vschile.rental.model.User;
import com.example.vschile.rental.repository.UserRepository;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/auth") @CrossOrigin("*")
public class AuthController {
 private final UserRepository repo;
 public AuthController(UserRepository r){repo=r;}
 @PostMapping("/register") public User register(@RequestBody User u){return repo.save(u);}
 @PostMapping("/login") public String login(@RequestBody User u){
  User db=repo.findByEmail(u.getEmail());
  return (db!=null && db.getPassword().equals(u.getPassword()))?"Login Success":"Invalid";
 }
}

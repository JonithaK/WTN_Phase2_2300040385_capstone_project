package com.example.vschile.rental.repository;
import com.example.vschile.rental.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
public interface UserRepository extends JpaRepository<User,Long>{ User findByEmail(String email); }

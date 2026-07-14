package com.example.springboot2;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepositry  extends JpaRepository<Users,Integer> {
    Users findByname(String username);
}

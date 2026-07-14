package com.example.springboot2;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService implements UserDetailsService {
    @Autowired
     UserRepositry userRepositry;
//Encrypt the password
    private BCryptPasswordEncoder encoder=new BCryptPasswordEncoder();

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Users u=userRepositry.findByname(username);
        return new UserDetails1(u);
    }

    public Users insertdata(Users u) {
//encrypt the password
        u.setPassword(encoder.encode(u.getPassword()));
        return userRepositry.save(u);
    }

    public List<Users> fetch() {
        return userRepositry.findAll();
    }
}

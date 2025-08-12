package com.tiffino.controller;

import com.tiffino.model.User;
import com.tiffino.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired private UserRepository userRepo;
    @Autowired private BCryptPasswordEncoder passwordEncoder;

    @PostMapping("/register")
    public User register(@RequestBody Map<String,String> body){
        String name = body.get("name"); String email = body.get("email"); String pass = body.get("password");
        if(userRepo.findByEmail(email).isPresent()) throw new RuntimeException("Email exists");
        User u = new User(name,email,passwordEncoder.encode(pass),"USER");
        return userRepo.save(u);
    }

    @PostMapping("/login")
    public User login(@RequestBody Map<String,String> body){
        String email = body.get("email"); String pass = body.get("password");
        User u = userRepo.findByEmail(email).orElseThrow(() -> new RuntimeException("Invalid credentials"));
        if(!passwordEncoder.matches(pass, u.getPassword())) throw new RuntimeException("Invalid credentials");
        u.setPassword(null);
        return u;
    }
}

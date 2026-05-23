package com.example.demo.controller;

import com.example.demo.model.User;
import com.example.demo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = {"https://fe-xi-kohl.vercel.app", "http://localhost:5173"})
@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private UserRepository userRepository;

    @PostMapping("/register")
    public ResponseEntity<String> registerUser(@RequestBody User requestUser) {
        
        if (userRepository.findByUsername(requestUser.getUsername()).isPresent()) {
            return ResponseEntity.badRequest().body("Lỗi: Email hoặc tên đăng nhập đã tồn tại!");
        }

        User newUser = new User();
        newUser.setUsername(requestUser.getUsername());
        newUser.setPasswordHash(requestUser.getPasswordHash()); 
        newUser.setAuthProvider("LOCAL");

        userRepository.save(newUser);

        return ResponseEntity.ok("Tạo tài khoản học viên thành công!");
    }
}

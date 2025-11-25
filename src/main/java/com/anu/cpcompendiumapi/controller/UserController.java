package com.anu.cpcompendiumapi.controller;

import com.anu.cpcompendiumapi.entity.User;
import com.anu.cpcompendiumapi.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> credentials) {
        try {
            User user = userService.login(credentials.get("username"), credentials.get("password"));
            return ResponseEntity.ok(user);
        } catch (Exception e) {
            return ResponseEntity.status(401).body(e.getMessage());
        }
    }

    @PutMapping("/{id}/password")
    public ResponseEntity<?> updatePassword(@PathVariable Long id, @RequestBody Map<String, String> payload) {
        userService.updatePassword(id, payload.get("password"));
        return ResponseEntity.ok("Password updated");
    }
    
    // Endpoint to manually add users via API/Postman
    @PostMapping("/register")
    public ResponseEntity<User> register(@RequestBody Map<String, String> credentials) {
        User newUser = userService.createUser(credentials.get("username"), credentials.get("password"));
        return ResponseEntity.ok(newUser);
    }
}
package com.substring.auth.auth_app_backend.controllers;

import com.substring.auth.auth_app_backend.dtos.UserDtos;
import com.substring.auth.auth_app_backend.services.UserService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/api/v1/users")   // also fix vi -> v1
@AllArgsConstructor
public class UserController {

    private final UserService userService;

    // Create user API
    @PostMapping
    public ResponseEntity<UserDtos> createUser(@RequestBody UserDtos userDtos) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(userService.createUser(userDtos));
    }

    // Get All Users API
    @GetMapping
    public ResponseEntity<Iterable<UserDtos>> getAllUsers() {
        return ResponseEntity.ok(userService.getAllUsers());
    }
}

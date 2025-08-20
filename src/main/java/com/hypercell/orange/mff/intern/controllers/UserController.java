package com.hypercell.orange.mff.intern.controllers;

import com.hypercell.orange.mff.intern.domain.User;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.hypercell.orange.mff.intern.services.api.UserServiceAPI;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
public class UserController {
    private final UserServiceAPI userServiceApi;


    @PostMapping
    public ResponseEntity<User> addUser(@RequestBody User user) {
         userServiceApi.addUser(user);
         return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @GetMapping
    public ResponseEntity<List<User>> showUsers() {
        return ResponseEntity.ok(userServiceApi.getUsers());
    }

    @GetMapping("/{username}")
    public ResponseEntity<User> getUserById(@PathVariable("username") String x) {
        User user = userServiceApi.getUser(x);
        if (user == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(userServiceApi.getUser(x));
    }
}

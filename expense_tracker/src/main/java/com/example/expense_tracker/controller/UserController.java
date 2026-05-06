
package com.example.expense_tracker.controller;

import com.example.expense_tracker.entity.User;
import com.example.expense_tracker.service.UserService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService service;

    // Register User
    @PostMapping("/register")
    public User register(@RequestBody User user) {
        return service.register(user);
    }

    // Login User
    @PostMapping("/login")
    public User login(@RequestBody User user) {
        return service.login(
                user.getEmail(),
                user.getPassword()
        );
    }

    // Logout Message
    @GetMapping("/logout")
    public String logout() {
        return "Logout Successful";
    }

    @GetMapping("/all")
public List<User> getAllUsers() {
    return service.getAllUsers();
}

@DeleteMapping("/delete/{id}")
public String deleteUser(@PathVariable Long id) {

    service.deleteUser(id);

    return "User Deleted Successfully";
}
}
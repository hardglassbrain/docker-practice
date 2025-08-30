package com.example.docker_practice.controller;

import lombok.RequiredArgsConstructor;
import com.example.docker_practice.model.User;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import com.example.docker_practice.service.UserService;

import java.util.List;

@RestController
@RequestMapping("api/user")
@RequiredArgsConstructor
public class UserController {

    private final UserService service;

    @GetMapping
    public List<User> all() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public User one(@PathVariable Long id) {
        return service.getUser(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public User create(@RequestBody User user) {
        return service.save(user);
    }

    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}

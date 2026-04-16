package com.akshat.restapi.controller;

import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/users")
public class UserController {

    private List<String> users = new ArrayList<>();

    @GetMapping
    public List<String> getUsers() {
        return users;
    }

    @PostMapping
    public String addUser(@RequestBody String name) {
        users.add(name);
        return "User added: " + name;
    }
}
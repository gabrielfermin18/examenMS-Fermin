package com.fermin.controller;

import com.fermin.entity.users;
import com.fermin.service.usersService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class usersController {
    @Autowired
    private usersService users_Service;

    @GetMapping
    public ResponseEntity<List<users>> allUsers(){
        return ResponseEntity.ok().body(users_Service.allUsers());
    }
}

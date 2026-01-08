package com.example.rpg_ia.controller;

import com.example.rpg_ia.dto.UserRequest;
import com.example.rpg_ia.entity.User;
import com.example.rpg_ia.service.UserService;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    public ResponseEntity<User> criar(@RequestBody UserRequest request) {
        User user = userService.criarUsuario(request);
        return ResponseEntity.ok(user);
    }

    @GetMapping
    public List<User> listarUsuarios() {
        return userService.listarTodos();
    }
}

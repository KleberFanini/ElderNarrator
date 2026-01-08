package com.example.rpg_ia.service;

import com.example.rpg_ia.dto.UserRequest;
import com.example.rpg_ia.entity.User;
import com.example.rpg_ia.repository.UserRepository;

import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User criarUsuario(UserRequest request) {
        User user = new User();
        user.setNome(request.getNome());
        user.setEmail(request.getEmail());
        user.setSenha(request.getSenha()); // depois a gente criptografa

        return userRepository.save(user);
    }

    public List<User> listarTodos() {
        return userRepository.findAll();
    }
}

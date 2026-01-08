package com.example.rpg_ia.controller;

import com.example.rpg_ia.dto.PersonagemRequest;
import com.example.rpg_ia.entity.Personagem;
import com.example.rpg_ia.service.PersonagemService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/personagens")
public class PersonagemController {

    private final PersonagemService personagemService;

    public PersonagemController(PersonagemService personagemService) {
        this.personagemService = personagemService;
    }

    @PostMapping
    public ResponseEntity<Personagem> criar(@RequestBody PersonagemRequest request) {
        Personagem personagem = personagemService.criar(request);
        return ResponseEntity.ok(personagem);
    }
}
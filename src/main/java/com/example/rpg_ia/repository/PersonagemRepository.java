package com.example.rpg_ia.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.rpg_ia.entity.Personagem;

import java.util.UUID;

public interface PersonagemRepository extends JpaRepository<Personagem, UUID> {
}
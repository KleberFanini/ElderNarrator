package com.example.rpg_ia.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.rpg_ia.entity.Mesa;

import java.util.UUID;

public interface MesaRepository extends JpaRepository<Mesa, UUID> {
}
package com.example.rpg_ia.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.util.UUID;

@Entity
@Data
public class ParticipacaoMesa {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne
    private User usuario;

    @ManyToOne
    private Mesa mesa;

    @Enumerated(EnumType.STRING)
    private PapelMesa papel; // MESTRE ou JOGADOR
}

package com.example.rpg_ia.dto;

import java.util.UUID;
import lombok.Data;

@Data
public class PersonagemRequest {

    private String nome;
    private String classe;
    private String raca;

    private UUID usuarioId;
    private UUID mesaId;
}

package com.example.rpg_ia.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class HistoricoMesa {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long mesaId;
    private Long personagemId;

    @Column(columnDefinition = "TEXT")
    private String acaoJogador;

    @Column(columnDefinition = "TEXT")
    private String respostaMestre;

    private LocalDateTime dataHora;

    public HistoricoMesa() {
        this.dataHora = LocalDateTime.now();
    }

    // getters e setters
    public Long getId() { return id; }

    public Long getMesaId() { return mesaId; }
    public void setMesaId(Long mesaId) { this.mesaId = mesaId; }

    public Long getPersonagemId() { return personagemId; }
    public void setPersonagemId(Long personagemId) { this.personagemId = personagemId; }

    public String getAcaoJogador() { return acaoJogador; }
    public void setAcaoJogador(String acaoJogador) { this.acaoJogador = acaoJogador; }

    public String getRespostaMestre() { return respostaMestre; }
    public void setRespostaMestre(String respostaMestre) { this.respostaMestre = respostaMestre; }

    public LocalDateTime getDataHora() { return dataHora; }
}

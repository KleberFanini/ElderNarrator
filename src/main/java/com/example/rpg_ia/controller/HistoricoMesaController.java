package com.example.rpg_ia.controller;

import com.example.rpg_ia.entity.HistoricoMesa;
import com.example.rpg_ia.repository.HistoricoMesaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/historico")
public class HistoricoMesaController {

    @Autowired
    private HistoricoMesaRepository historicoMesaRepository;

    @GetMapping("/mesa/{mesaId}")
    public List<HistoricoMesa> listarHistorico(@PathVariable Long mesaId) {
        return historicoMesaRepository.findByMesaIdOrderByDataHoraAsc(mesaId);
    }
}

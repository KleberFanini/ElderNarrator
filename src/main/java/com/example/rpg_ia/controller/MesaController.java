package com.example.rpg_ia.controller;

import com.example.rpg_ia.dto.MesaRequest;
import com.example.rpg_ia.entity.Mesa;
import com.example.rpg_ia.service.MesaService;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/mesas")
public class MesaController {

    private final MesaService mesaService;

    public MesaController(MesaService mesaService) {
        this.mesaService = mesaService;
    }

    @PostMapping
    public ResponseEntity<Mesa> criarMesa(@RequestBody MesaRequest request) {
        Mesa mesa = mesaService.criarMesa(request);
        return ResponseEntity.ok(mesa);
    }

    @GetMapping
    public List<Mesa> listarMesas() {
        return mesaService.listarTodas();
    }
}

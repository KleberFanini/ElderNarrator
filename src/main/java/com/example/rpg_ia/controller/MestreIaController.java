package com.example.rpg_ia.controller;

import com.example.rpg_ia.dto.AcaoRequest;
import com.example.rpg_ia.service.MestreIaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/mestre")
public class MestreIaController {

    @Autowired
    private MestreIaService mestreIaService;

    @PostMapping("/acao")
    public String receberAcao(@RequestBody AcaoRequest request) {

        String contexto = "Mesa " + request.getMesaId();

        return mestreIaService.processarAcao(
                contexto,
                request.getAcao()
        );
    }
}

package com.example.rpg_ia.controller;

import com.example.rpg_ia.dto.AcaoRequest;
import com.example.rpg_ia.service.MestreIaService;
import org.springframework.messaging.handler.annotation.DestinationVariable;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;

@Controller
public class MestreIaWsController {

    private final MestreIaService mestreIaService;

    public MestreIaWsController(MestreIaService mestreIaService) {
        this.mestreIaService = mestreIaService;
    }

    @MessageMapping("/mesa/{mesaId}/acao")
    @SendTo("/topic/mesa/{mesaId}")
    public String receberAcao(
            @DestinationVariable Long mesaId,
            AcaoRequest request
    ) {
        return mestreIaService.processarAcao(
                mesaId,
                request.getPersonagemId(), // ← Adicione este campo no AcaoRequest
                request.getAcao()
        );
    }
}

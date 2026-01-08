package com.example.rpg_ia.controller;

import com.example.rpg_ia.dto.MensagemChat;
import com.example.rpg_ia.service.MestreIaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;

@Controller
public class ChatController {

    @Autowired
    private SimpMessagingTemplate messagingTemplate;

    @Autowired
    private MestreIaService mestreIaService;

    @MessageMapping("/acao")
    public void receberAcao(MensagemChat mensagem) {

        // 1️⃣ Broadcast da ação do jogador
        messagingTemplate.convertAndSend(
                "/topic/mesa/" + mensagem.getMesaId(),
                mensagem
        );

        // 2️⃣ Mestre IA responde
        String resposta = mestreIaService.processarAcao(
                mensagem.getMesaId(),
                1L, // personagemId (depois ligamos certo)
                mensagem.getConteudo()
        );

        MensagemChat respostaMestre = new MensagemChat();
        respostaMestre.setMesaId(mensagem.getMesaId());
        respostaMestre.setAutor("Mestre");
        respostaMestre.setConteudo(resposta);

        messagingTemplate.convertAndSend(
                "/topic/mesa/" + mensagem.getMesaId(),
                respostaMestre
        );
    }
}

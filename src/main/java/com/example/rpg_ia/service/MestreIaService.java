package com.example.rpg_ia.service;

import org.springframework.stereotype.Service;

@Service
public class MestreIaService {

    public String processarAcao(String contexto, String acaoJogador) {

        // Por enquanto simples (depois vira IA de verdade)
        return """
        O mestre observa atentamente...
        Você realiza a ação: "%s"

        Algo acontece no mundo...
        """.formatted(acaoJogador);
    }
}
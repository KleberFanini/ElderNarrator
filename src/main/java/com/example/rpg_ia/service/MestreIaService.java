package com.example.rpg_ia.service;

import com.example.rpg_ia.entity.HistoricoMesa;
import com.example.rpg_ia.repository.HistoricoMesaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class MestreIaService {
    
    @Autowired
    private HistoricoMesaRepository historicoMesaRepository;

    public String processarAcao(Long mesaId, Long personagemId, String acaoJogador) {

        // Por enquanto simples (depois vira IA de verdade)
        String resposta = """
        O mestre observa atentamente...
        Você realiza a ação: "%s"

        Algo acontece no mundo...
        """.formatted(acaoJogador);

         HistoricoMesa historico = new HistoricoMesa();
        historico.setMesaId(mesaId);
        historico.setPersonagemId(personagemId);
        historico.setAcaoJogador(acaoJogador);
        historico.setRespostaMestre(resposta);

        historicoMesaRepository.save(historico);

        return resposta;
    }
}
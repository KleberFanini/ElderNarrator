package com.example.rpg_ia.service;

import com.example.rpg_ia.entity.HistoricoMesa;
import com.example.rpg_ia.repository.HistoricoMesaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MestreIaService {

    @Autowired
    private HistoricoMesaRepository historicoMesaRepository;

    @Autowired
    private IaClientService iaClientService;

    public String processarAcao(Long mesaId, Long personagemId, String acaoJogador) {

        // 1️⃣ Buscar histórico da mesa
        List<HistoricoMesa> historico = historicoMesaRepository.findByMesaIdOrderByDataHoraAsc(mesaId);

        // 2️⃣ Montar contexto narrativo
        StringBuilder contexto = new StringBuilder();
        for (HistoricoMesa h : historico) {
            contexto.append("Jogador: ")
                    .append(h.getAcaoJogador())
                    .append("\nMestre: ")
                    .append(h.getRespostaMestre())
                    .append("\n\n");
        }

        // 3️⃣ Gerar resposta baseada no contexto
        String resposta = gerarRespostaNarrativa(contexto.toString(), acaoJogador);

        // 4️⃣ Salvar novo histórico
        HistoricoMesa novo = new HistoricoMesa();
        novo.setMesaId(mesaId);
        novo.setPersonagemId(personagemId);
        novo.setAcaoJogador(acaoJogador);
        novo.setRespostaMestre(resposta);

        historicoMesaRepository.save(novo);

        return resposta;
    }

    private String gerarRespostaNarrativa(String contexto, String novaAcao) {

        String prompt = """
                Você é um Mestre de RPG experiente e narrativo.

                Contexto da história até agora:
                %s

                Ação do jogador:
                "%s"

                Narre a continuação da história de forma imersiva,
                sem controlar o personagem do jogador.
                """.formatted(contexto, novaAcao);

        return iaClientService.gerarNarrativa(prompt);
    }
}
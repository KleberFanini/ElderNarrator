package com.example.rpg_ia.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class IaClientService {

    @Value("${ia.api.key}")
    private String iaApiKey;

    public String gerarNarrativa(String prompt) {

        return """
                [Mestre IA]
                %s

                O mundo reage de forma viva e imprevisível.
                """.formatted(prompt);
    }
}

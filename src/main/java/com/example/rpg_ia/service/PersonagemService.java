package com.example.rpg_ia.service;

import com.example.rpg_ia.dto.PersonagemRequest;
import com.example.rpg_ia.entity.Mesa;
import com.example.rpg_ia.entity.Personagem;
import com.example.rpg_ia.entity.User;
import com.example.rpg_ia.repository.MesaRepository;
import com.example.rpg_ia.repository.PersonagemRepository;
import com.example.rpg_ia.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class PersonagemService {

    private final PersonagemRepository personagemRepository;
    private final UserRepository userRepository;
    private final MesaRepository mesaRepository;

    public PersonagemService(
            PersonagemRepository personagemRepository,
            UserRepository userRepository,
            MesaRepository mesaRepository
    ) {
        this.personagemRepository = personagemRepository;
        this.userRepository = userRepository;
        this.mesaRepository = mesaRepository;
    }

    public Personagem criar(PersonagemRequest request) {

        User usuario = userRepository.findById(request.getUsuarioId())
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));

        Mesa mesa = mesaRepository.findById(request.getMesaId())
                .orElseThrow(() -> new RuntimeException("Mesa não encontrada"));

        Personagem personagem = new Personagem();
        personagem.setNome(request.getNome());
        personagem.setClasse(request.getClasse());
        personagem.setRaca(request.getRaca());
        personagem.setUsuario(usuario);
        personagem.setMesa(mesa);

        return personagemRepository.save(personagem);
    }
}

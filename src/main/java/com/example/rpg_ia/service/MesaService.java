package com.example.rpg_ia.service;

import com.example.rpg_ia.dto.MesaRequest;
import com.example.rpg_ia.entity.Mesa;
import com.example.rpg_ia.repository.MesaRepository;

import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class MesaService {

    private final MesaRepository mesaRepository;

    public MesaService(MesaRepository mesaRepository) {
        this.mesaRepository = mesaRepository;
    }

    public Mesa criarMesa(MesaRequest request) {
        Mesa mesa = new Mesa();
        mesa.setNome(request.getNome());
        mesa.setSistema(request.getSistema());

        return mesaRepository.save(mesa);
    }

    public List<Mesa> listarTodas() {
        return mesaRepository.findAll();
    }
}
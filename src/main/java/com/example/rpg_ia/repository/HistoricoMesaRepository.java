package com.example.rpg_ia.repository;

import com.example.rpg_ia.entity.HistoricoMesa;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface HistoricoMesaRepository extends JpaRepository<HistoricoMesa, Long> {

    List<HistoricoMesa> findByMesaIdOrderByDataHoraAsc(Long mesaId);
}
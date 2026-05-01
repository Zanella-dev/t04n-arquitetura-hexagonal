package com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.out.persistence.repository;

import com.fag.lucasmartins.arquitetura_software.application.ports.out.persistence.PedidoRepositoryPort;
import com.fag.lucasmartins.arquitetura_software.core.domain.bo.PedidoBO;
import com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.out.persistence.entity.PedidoEntity;
import com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.out.persistence.mapper.PedidoMapper;
import com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.out.persistence.jpa.PedidoJpaRepository;

import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public class PedidoRepositoryAdapter implements PedidoRepositoryPort {

    private final PedidoJpaRepository pedidoJpaRepository;

    public PedidoRepositoryAdapter(PedidoJpaRepository pedidoJpaRepository) {
        this.pedidoJpaRepository = pedidoJpaRepository;
    }

    @Override
    public PedidoBO salvar(PedidoBO pedidoBO) {
        final PedidoEntity entity = PedidoMapper.toEntity(pedidoBO);

        if (entity.getId() == null) {
            entity.setId(UUID.randomUUID());
        }
        final PedidoEntity pedidoSalvo = pedidoJpaRepository.save(entity);
        return PedidoMapper.toBO(pedidoSalvo);
    }
}

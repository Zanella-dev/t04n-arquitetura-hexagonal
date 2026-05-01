package com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.out.persistence.jpa;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.out.persistence.entity.PedidoEntity;

public interface PedidoJpaRepository extends JpaRepository<PedidoEntity, UUID> {
}

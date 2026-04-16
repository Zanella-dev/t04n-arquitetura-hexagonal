package com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.out.persistence.h2.jpa;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.out.persistence.h2.entity.PessoaEntity;

// Aqui o Spring faz a mágica de criar os inserts, updates, etc.
public interface PessoaJpaRepository extends JpaRepository<PessoaEntity, UUID> {
}
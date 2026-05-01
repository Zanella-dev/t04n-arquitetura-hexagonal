package com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.out.persistence.jpa;

import org.springframework.data.jpa.repository.JpaRepository;

import com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.out.persistence.entity.PessoaEntity;

public interface PessoaJpaRepository extends JpaRepository<PessoaEntity, Integer> {
}

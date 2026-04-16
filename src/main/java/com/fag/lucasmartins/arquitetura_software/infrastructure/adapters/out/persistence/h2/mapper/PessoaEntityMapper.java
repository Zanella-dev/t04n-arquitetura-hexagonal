package com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.out.persistence.h2.mapper;

import com.fag.lucasmartins.arquitetura_software.core.domain.bo.PessoaBO;
import com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.out.persistence.h2.entity.PessoaEntity;

public class PessoaEntityMapper {
    
    // Converte da Regra de Negócio (BO) para o Banco (Entity)
    public static PessoaEntity toEntity(PessoaBO bo) {
        PessoaEntity entity = new PessoaEntity();
        entity.setId(bo.getId());
        entity.setNomeCompleto(bo.getNomeCompleto());
        entity.setCpf(bo.getCpf());
        entity.setDataNascimento(bo.getDataNascimento());
        entity.setEmail(bo.getEmail());
        entity.setTelefone(bo.getTelefone());
        return entity;
    }

    // Converte do Banco (Entity) para a Regra de Negócio (BO)
    public static PessoaBO toBO(PessoaEntity entity) {
        return new PessoaBO(
            entity.getId(),
            entity.getNomeCompleto(),
            entity.getCpf(),
            entity.getDataNascimento(),
            entity.getEmail(),
            entity.getTelefone()
        );
    }
}
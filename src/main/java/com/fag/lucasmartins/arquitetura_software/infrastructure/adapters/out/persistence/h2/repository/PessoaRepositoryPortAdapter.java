package com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.out.persistence.h2.repository;

import org.springframework.stereotype.Component;

import com.fag.lucasmartins.arquitetura_software.application.ports.out.persistence.h2.PessoaRepositoryPort;
import com.fag.lucasmartins.arquitetura_software.core.domain.bo.PessoaBO;
import com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.out.persistence.h2.entity.PessoaEntity;
import com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.out.persistence.h2.jpa.PessoaJpaRepository;
import com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.out.persistence.h2.mapper.PessoaEntityMapper;

// O @Component diz ao Spring para injetar isso lá no PessoaService
@Component
public class PessoaRepositoryPortAdapter implements PessoaRepositoryPort {

    private final PessoaJpaRepository jpaRepository;

    public PessoaRepositoryPortAdapter(PessoaJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public PessoaBO salvar(PessoaBO pessoaBO) {
        // 1. O Adaptador recebe o BO e traduz para Entity
        PessoaEntity entity = PessoaEntityMapper.toEntity(pessoaBO);
        
        // 2. Salva no banco de dados H2
        PessoaEntity savedEntity = jpaRepository.save(entity);
        
        // 3. Traduz a Entity salva de volta para BO e retorna
        return PessoaEntityMapper.toBO(savedEntity);
    }
}
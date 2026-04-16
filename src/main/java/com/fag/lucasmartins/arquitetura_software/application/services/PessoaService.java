package com.fag.lucasmartins.arquitetura_software.application.services;

import org.springframework.stereotype.Service;

import com.fag.lucasmartins.arquitetura_software.application.ports.in.service.PessoaServicePort;
import com.fag.lucasmartins.arquitetura_software.application.ports.out.persistence.h2.PessoaRepositoryPort;
import com.fag.lucasmartins.arquitetura_software.core.domain.bo.PessoaBO;

@Service
public class PessoaService implements PessoaServicePort {

    private final PessoaRepositoryPort pessoaRepositoryPort;

    public PessoaService(PessoaRepositoryPort pessoaRepositoryPort) {
        this.pessoaRepositoryPort = pessoaRepositoryPort;
    }

    @Override
    public PessoaBO cadastrar(PessoaBO pessoaBO) {
        // Como estamos usando um Modelo Rico, as validações de CPF, Idade, etc., 
        // já aconteceram no momento em que o PessoaBO foi criado.
        // O papel do Service é apenas orquestrar: pegar o BO e mandar para a porta de saída salvar.
        return pessoaRepositoryPort.salvar(pessoaBO);
    }
}
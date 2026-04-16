package com.fag.lucasmartins.arquitetura_software.application.ports.out.persistence.h2;

import com.fag.lucasmartins.arquitetura_software.core.domain.bo.PessoaBO;

public interface PessoaRepositoryPort {
    // O nosso Domínio está dizendo: "Eu não sei como você vai salvar isso (se é MySQL, H2, arquivo de texto), 
    // mas eu preciso de alguém que pegue esse PessoaBO e salve!"
    PessoaBO salvar(PessoaBO pessoaBO);
}
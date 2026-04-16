package com.fag.lucasmartins.arquitetura_software.application.ports.in.service;

import com.fag.lucasmartins.arquitetura_software.core.domain.bo.PessoaBO;

public interface PessoaServicePort {
    // Este é o contrato: qualquer um que quiser usar o caso de uso de Pessoa, 
    // terá que chamar esse método de cadastro.
    PessoaBO cadastrar(PessoaBO pessoaBO);
}
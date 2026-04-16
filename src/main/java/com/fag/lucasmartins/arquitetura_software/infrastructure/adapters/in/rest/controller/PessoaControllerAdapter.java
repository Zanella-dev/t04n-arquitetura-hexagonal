package com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.in.rest.controller;

import com.fag.lucasmartins.arquitetura_software.application.ports.in.service.PessoaServicePort;
import com.fag.lucasmartins.arquitetura_software.core.domain.bo.PessoaBO;
import com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.in.rest.dto.PessoaRequestDTO;
import com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.in.rest.dto.PessoaResponseDTO;
import com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.in.rest.mapper.PessoaDTOMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/pessoas")
public class PessoaControllerAdapter {

    // A injeção de dependência aponta para a Interface (A Porta) e não para a implementação direta!
    private final PessoaServicePort pessoaServicePort;

    public PessoaControllerAdapter(PessoaServicePort pessoaServicePort) {
        this.pessoaServicePort = pessoaServicePort;
    }

    @PostMapping
    public ResponseEntity<PessoaResponseDTO> cadastrar(@RequestBody PessoaRequestDTO requestDTO) {
        // 1. Recebe o DTO e converte para BO
        PessoaBO pessoaBO = PessoaDTOMapper.toBO(requestDTO);
        
        // 2. Manda para o Maestro (Service) fazer o trabalho de cadastro
        PessoaBO pessoaSalva = pessoaServicePort.cadastrar(pessoaBO);
        
        // 3. Pega o BO salvo (agora com ID) e converte de volta para DTO para mostrar na tela
        PessoaResponseDTO responseDTO = PessoaDTOMapper.toDTO(pessoaSalva);
        
        // Retorna o status HTTP 201 (Created) indicando sucesso
        return ResponseEntity.status(HttpStatus.CREATED).body(responseDTO);
    }
}
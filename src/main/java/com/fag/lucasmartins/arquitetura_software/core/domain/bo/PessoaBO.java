package com.fag.lucasmartins.arquitetura_software.core.domain.bo;

import java.time.LocalDate;
import java.time.Period;
import java.util.UUID;

import com.fag.lucasmartins.arquitetura_software.core.domain.exceptions.DomainException;

public class PessoaBO {
    private final UUID id;
    private final String nomeCompleto;
    private final String cpf;
    private final LocalDate dataNascimento;
    private final String email;
    private final String telefone;

    public PessoaBO(UUID id, String nomeCompleto, String cpf, LocalDate dataNascimento, String email, String telefone) {
        this.id = id != null ? id : UUID.randomUUID();
        this.nomeCompleto = nomeCompleto;
        this.cpf = cpf;
        this.dataNascimento = dataNascimento;
        this.email = email;
        this.telefone = telefone;
        
        validarRegrasDeNegocio();
    }

    private void validarRegrasDeNegocio() {
        if (this.dataNascimento == null || Period.between(this.dataNascimento, LocalDate.now()).getYears() < 18) {
            throw new DomainException("Idade mínima de 18 anos não atendida");
        }
        if (this.cpf == null || this.cpf.length() != 11 || !this.cpf.matches("\\d+")) {
            throw new DomainException("CPF deve conter 11 dígitos");
        }
        if (this.email == null || !this.email.contains("@")) {
            throw new DomainException("E-mail inválido");
        }
        if (this.telefone == null || this.telefone.length() != 11 || !this.telefone.matches("\\d+")) {
            throw new DomainException("Telefone deve conter 11 dígitos");
        }
    }

    public UUID getId() { return id; }
    public String getNomeCompleto() { return nomeCompleto; }
    public String getCpf() { return cpf; }
    public LocalDate getDataNascimento() { return dataNascimento; }
    public String getEmail() { return email; }
    public String getTelefone() { return telefone; }
}
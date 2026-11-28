package com.lojas.cliente.model;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

// classe do Cliente, serve como uma regra de negócio, mapeando tabelas e colunas com anotações como (@entity e @table).
// faz também relacionamento entre tabelas.

@Entity
@Table(name = "clientes")
public class Cliente {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nome;

    @Column(nullable = false, unique = true, length = 14)
    private String cpf;

    @Column(nullable = false, unique = true)
    private String email;

    private String telefone;
    
    @Column(name = "dt_ultima_compra")
    private LocalDate dataUltimaCompra;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private NivelCliente nivelCliente;

    public LocalDate getDataUltimaCompra() {
        return this.dataUltimaCompra;
    }

    public void setDataUltimaCompra(LocalDate dataUltimaCompra) {
        this.dataUltimaCompra = dataUltimaCompra;
    }

    public Cliente() {
    }

    public Cliente(String nome, String cpf, String email, String telefone, LocalDate dataUltimaCompra, NivelCliente nivelCliente) {
        this.nome = nome;
        this.cpf = cpf;
        this.email = email;
        this.telefone = telefone;
        this.dataUltimaCompra = dataUltimaCompra;
        this.nivelCliente = nivelCliente;
    }

    public Long getId() {
        return this.id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return this.nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCpf() {
        return this.cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getEmail() {
        return this.email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelefone() {
        return this.telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public NivelCliente getNivelCliente() {
        return this.nivelCliente;
    }

    public void setNivelCliente(NivelCliente nivelCliente) {
        this.nivelCliente = nivelCliente;
    }

}
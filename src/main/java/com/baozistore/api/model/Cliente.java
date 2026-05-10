package com.baozistore.api.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import java.time.LocalDate;

@Entity // Avisa ao banco de dados que isso vai virar uma tabela
public class Cliente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // ID automático (1, 2, 3...)
    private Long id;

    private String nome;

    private LocalDate clienteDesde;

    // --- Getters e Setters (Necessários para o Java ler e gravar os dados) ---

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public LocalDate getClienteDesde() {
        return clienteDesde;
    }

    public void setClienteDesde(LocalDate clienteDesde) {
        this.clienteDesde = clienteDesde;
    }
}
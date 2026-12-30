package com.example.continuum_control.model.entity;

import com.example.continuum_control.model.enums.eventoHistorico.Importancia;
import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
public class EventoHistorico {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String acontecimento;

    @Column(nullable = false)
    private String descricao;

    @Column(nullable = false)
    private LocalDate data;

    @Column(nullable = false)
    private String localizacao;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Importancia importancia;

    protected EventoHistorico() {}

    public EventoHistorico(String acontecimento, String descricao, LocalDate data, String localizacao, Importancia importancia) {
        this.acontecimento = acontecimento;
        this.descricao = descricao;
        this.data = data;
        this.localizacao = localizacao;
        this.importancia = importancia;
    }

    public Long getId() {
        return id;
    }

    public String getAcontecimento() {
        return acontecimento;
    }

    public void setAcontecimento(String acontecimento) {
        this.acontecimento = acontecimento;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public LocalDate getData() {
        return data;
    }

    public void setData(LocalDate data) {this.data = data;}

    public String getLocalizacao() {
        return localizacao;
    }

    public void setLocalizacao(String localizacao) {
        this.localizacao = localizacao;
    }

    public Importancia getImportancia() {
        return importancia;
    }

    public void setImportancia(Importancia importancia) {
        this.importancia = importancia;
    }
}

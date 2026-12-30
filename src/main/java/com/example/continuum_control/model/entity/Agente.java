package com.example.continuum_control.model.entity;

import com.example.continuum_control.model.enums.agente.EspecialidadeAgente;
import com.example.continuum_control.model.enums.agente.SituacaoAgente;
import jakarta.persistence.*;

@Entity
public class Agente {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nome;

    @Column(unique = true,  nullable = false)
    private String codigo;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EspecialidadeAgente especialidade;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private SituacaoAgente situacao;

    protected Agente() {} // Apenas para o JPA - Ele inicializa o objeto com os atributos todos null

    public Agente(String nome,
                  String codigo,
                  EspecialidadeAgente especialidade
    ) {
        this.nome = nome;
        this.codigo = codigo;
        this.especialidade = especialidade;
        this.situacao = SituacaoAgente.DISPONIVEL;
    }

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public EspecialidadeAgente getEspecialidade() {
        return especialidade;
    }

    public void setEspecialidade(EspecialidadeAgente especialidade) {
        this.especialidade = especialidade;
    }

    public SituacaoAgente getSituacao() {
        return situacao;
    }

    public void setSituacao(SituacaoAgente situacao) {
        this.situacao = situacao;
    }
}

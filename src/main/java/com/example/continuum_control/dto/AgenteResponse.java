package com.example.continuum_control.dto;

import com.example.continuum_control.model.entity.Agente;
import com.example.continuum_control.model.enums.EspecialidadeAgente;
import com.example.continuum_control.model.enums.SituacaoAgente;

public record AgenteResponse(
        Long id,
        String nome,
        String codigo,
        EspecialidadeAgente especialidade,
        SituacaoAgente situacao) {
    public static AgenteResponse de(Agente agente){
        return new AgenteResponse(
                agente.getId(),
                agente.getNome(),
                agente.getCodigo(),
                agente.getEspecialidade(),
                agente.getSituacao()
        );
    }
}

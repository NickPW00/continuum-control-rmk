package com.example.continuum_control.dto.agente;

import com.example.continuum_control.model.enums.agente.SituacaoAgente;
import jakarta.validation.constraints.NotNull;

public record NovaSituacaoRequest(
        @NotNull SituacaoAgente situacao
) {}

package com.example.continuum_control.dto.agente;

import com.example.continuum_control.model.enums.agente.EspecialidadeAgente;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record AgenteRequest(
        @NotBlank String nome,
        @NotBlank String codigo,
        @NotNull EspecialidadeAgente especialidade
        ) {}

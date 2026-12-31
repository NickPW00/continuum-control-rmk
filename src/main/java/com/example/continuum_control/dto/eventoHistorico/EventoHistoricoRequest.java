package com.example.continuum_control.dto.eventoHistorico;

import com.example.continuum_control.model.enums.eventoHistorico.Importancia;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public record EventoHistoricoRequest(
        @NotBlank @Size(max = 255)String acontecimento,
        @NotBlank @Size(max = 255) String descricao,
        @NotNull LocalDate data,
        @NotBlank @Size(max = 255)String localizacao,
        @NotNull Importancia importancia
) {
}

package com.example.continuum_control.dto.eventoHistorico;

import com.example.continuum_control.model.entity.EventoHistorico;
import com.example.continuum_control.model.enums.eventoHistorico.Importancia;
import java.time.LocalDate;

public record EventoHistoricoResponse (
        Long id,
        String acontecimento,
        String descricao,
        LocalDate data,
        String localizacao,
        Importancia importancia
) {
    public static EventoHistoricoResponse de(EventoHistorico evento) {
        return new EventoHistoricoResponse(
                evento.getId(),
                evento.getAcontecimento(),
                evento.getDescricao(),
                evento.getData(),
                evento.getLocalizacao(),
                evento.getImportancia()
        );
    }
}

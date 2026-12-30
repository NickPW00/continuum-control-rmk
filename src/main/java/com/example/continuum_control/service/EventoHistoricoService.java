package com.example.continuum_control.service;


import com.example.continuum_control.dto.agente.NovaSituacaoRequest;
import com.example.continuum_control.dto.eventoHistorico.EventoHistoricoRequest;
import com.example.continuum_control.dto.eventoHistorico.EventoHistoricoResponse;
import com.example.continuum_control.exception.ConflitoException;
import com.example.continuum_control.exception.NaoEncontradoException;
import com.example.continuum_control.model.entity.Agente;
import com.example.continuum_control.model.entity.EventoHistorico;
import com.example.continuum_control.model.enums.agente.SituacaoAgente;
import com.example.continuum_control.model.enums.eventoHistorico.Importancia;
import com.example.continuum_control.repository.EventoHistoricoRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class EventoHistoricoService {

    private final EventoHistoricoRepository eventoHistoricoRepository;

    public EventoHistoricoService(EventoHistoricoRepository eventoHistoricoRepository){
        this.eventoHistoricoRepository = eventoHistoricoRepository;
    }

    public EventoHistoricoResponse criar(EventoHistoricoRequest eventoHistoricoRequest) {
        EventoHistorico evento = new EventoHistorico(
                eventoHistoricoRequest.acontecimento(),
                eventoHistoricoRequest.descricao(),
                eventoHistoricoRequest.data(),
                eventoHistoricoRequest.localizacao(),
                eventoHistoricoRequest.importancia()
        );
        EventoHistorico salvo = eventoHistoricoRepository.save(evento);
        return EventoHistoricoResponse.de(salvo);
    }

    public EventoHistoricoResponse buscar(Long id){
        EventoHistorico evento = eventoHistoricoRepository.findById(id)
                .orElseThrow(() -> new NaoEncontradoException("Evento", id));
        return EventoHistoricoResponse.de(evento);
    }

    public List<EventoHistoricoResponse> listarTodos(
            LocalDate dataInicial,
            LocalDate dataFinal,
            Importancia importancia
    ) {
        List<EventoHistorico> eventos;

        if (dataInicial != null && dataFinal != null) {
            eventos = eventoHistoricoRepository.findByDataBetween(dataInicial, dataFinal);
        } else if (importancia != null){
            eventos = eventoHistoricoRepository.findByImportancia(importancia);
        } else {
            eventos = eventoHistoricoRepository.findAll();
        }
        return eventos
                .stream()
                .map(EventoHistoricoResponse::de)
                .toList();
    }

    public EventoHistoricoResponse editar(EventoHistoricoRequest eventoRequest, Long id) {
        EventoHistorico evento = eventoHistoricoRepository.findById(id)
                .orElseThrow(() -> new NaoEncontradoException("Evento", id));

        evento.setAcontecimento(eventoRequest.acontecimento());
        evento.setData(eventoRequest.data());
        evento.setDescricao(eventoRequest.descricao());
        evento.setLocalizacao(eventoRequest.localizacao());
        evento.setImportancia(eventoRequest.importancia());

        EventoHistorico salvo = eventoHistoricoRepository.save(evento);

        return EventoHistoricoResponse.de(salvo);
    }

    public void remover(Long id){
        if(!eventoHistoricoRepository.existsById(id)){
            throw new NaoEncontradoException("Evento", id);
        }
        eventoHistoricoRepository.deleteById(id);
    }
}


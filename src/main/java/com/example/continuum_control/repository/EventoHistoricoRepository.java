package com.example.continuum_control.repository;

import com.example.continuum_control.model.entity.EventoHistorico;
import com.example.continuum_control.model.enums.eventoHistorico.Importancia;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface EventoHistoricoRepository extends JpaRepository<EventoHistorico, Long> {

    List<EventoHistorico> findByDataBetween(LocalDate inicio, LocalDate fim);

    List<EventoHistorico> findByImportancia(Importancia importancia);
}

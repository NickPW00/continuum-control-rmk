package com.example.continuum_control.controller;

import com.example.continuum_control.dto.eventoHistorico.EventoHistoricoRequest;
import com.example.continuum_control.dto.eventoHistorico.EventoHistoricoResponse;
import com.example.continuum_control.model.enums.eventoHistorico.Importancia;
import com.example.continuum_control.service.EventoHistoricoService;
import jakarta.validation.Valid;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.net.URI;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/eventos")
public class EventoHistoricoController {
    private final EventoHistoricoService service;

    public EventoHistoricoController(EventoHistoricoService service){
        this.service = service;
    }

    @GetMapping("/{id}")
    public EventoHistoricoResponse buscar(@PathVariable Long id){
        return service.buscar(id);
    }

    @GetMapping
    public List<EventoHistoricoResponse> listarTodos(
            @RequestParam(required = false)@DateTimeFormat(iso = DateTimeFormat.ISO.DATE)LocalDate inicio,
            @RequestParam(required = false)@DateTimeFormat(iso = DateTimeFormat.ISO.DATE)LocalDate fim,
            @RequestParam(required = false)Importancia importancia
            )
    {
        if ((inicio != null &&  fim == null) || (inicio == null && fim != null) || (inicio != null && inicio.isAfter(fim))){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Preencha corretamente o periodo inicial e final juntos.");
        }
        if (inicio != null && importancia != null){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Use um filtro por vez.");
        }
        return service.listarTodos(inicio, fim, importancia);
    }

    @PreAuthorize("hasAnyRole('ADMINISTRADOR', 'SUPERVISOR', 'OPERADOR')")
    @PostMapping
    public ResponseEntity<EventoHistoricoResponse> criar(@Valid @RequestBody EventoHistoricoRequest request){
        EventoHistoricoResponse criado = service.criar(request);
        URI endereco = URI.create("/eventos/" + criado.id());
        return ResponseEntity.created(endereco).body(criado);
    }

    @PreAuthorize("hasAnyRole('ADMINISTRADOR', 'SUPERVISOR', 'OPERADOR')")
    @PutMapping("/{id}")
    public EventoHistoricoResponse editar(@Valid @RequestBody EventoHistoricoRequest request, @PathVariable Long id){
        return service.editar(request, id);
    }

    @PreAuthorize("hasAnyRole('ADMINISTRADOR', 'SUPERVISOR', 'OPERADOR')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> remover(@PathVariable Long id){
        service.remover(id);
        return ResponseEntity.noContent().build();
    }
}

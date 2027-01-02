package com.example.continuum_control.controller;

import com.example.continuum_control.dto.agente.AgenteRequest;
import com.example.continuum_control.dto.agente.AgenteResponse;
import com.example.continuum_control.dto.agente.NovaSituacaoRequest;
import com.example.continuum_control.model.enums.agente.EspecialidadeAgente;
import com.example.continuum_control.model.enums.agente.SituacaoAgente;
import com.example.continuum_control.service.AgenteService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/agentes")
public class AgenteController {

    private final AgenteService service;

    public AgenteController(AgenteService service){
        this.service = service;
    }

    @GetMapping("/{id}")
    public AgenteResponse buscar(@PathVariable Long id){
        return service.buscar(id);
    }

    @GetMapping
    public List<AgenteResponse> listarTodos(
            @RequestParam(required = false) EspecialidadeAgente especialidade,
            @RequestParam(required = false) SituacaoAgente situacao
    )
    {
        if (situacao != null && especialidade != null){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Use um filtro por vez.");
        }
        return service.listarTodos(especialidade, situacao);
    }

    @PreAuthorize("hasRole('ADMINISTRADOR')")
    @PostMapping
    public ResponseEntity<AgenteResponse> criar(@Valid @RequestBody AgenteRequest request){
        AgenteResponse criado = service.criar(request);
        URI endereco = URI.create("/agentes/" + criado.id());
        return ResponseEntity.created(endereco).body(criado); // Created faz mostrar codigo 201 e o endereco mostra o location
    }

    @PreAuthorize("hasRole('ADMINISTRADOR')")
    @PutMapping("/{id}")
    public AgenteResponse editar(@Valid @RequestBody AgenteRequest request, @PathVariable Long id){
        return service.editar(request, id);
    }

    @PreAuthorize("hasAnyRole('ADMINISTRADOR', 'SUPERVISOR')")
    @PatchMapping("/{id}/situacao")
    public AgenteResponse alterarSituacao(@Valid @RequestBody NovaSituacaoRequest request, @PathVariable Long id) {
        return service.alterarSituacao(request, id);
    }

    @PreAuthorize("hasRole('ADMINISTRADOR')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> remover(@PathVariable Long id){
        service.remover(id);
        return ResponseEntity.noContent().build();
    }
}

package com.example.continuum_control.controller;

import com.example.continuum_control.dto.AgenteRequest;
import com.example.continuum_control.dto.AgenteResponse;
import com.example.continuum_control.service.AgenteService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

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
    public List<AgenteResponse> listar(){
        return service.listarTodos();
    }

    @PostMapping
    public ResponseEntity<AgenteResponse> criar(@Valid @RequestBody AgenteRequest request){
        AgenteResponse criado = service.criar(request);
        URI endereco = URI.create("/agentes/" + criado.id());
        return ResponseEntity.created(endereco).body(criado); // Created faz mostrar codigo 201 e o endereco mostra o location
    }

    @PutMapping("/{id}")
    public AgenteResponse editar(@Valid @RequestBody AgenteRequest request, @PathVariable Long id){
        return service.editar(request, id);

    }
}

package com.example.continuum_control.service;

import com.example.continuum_control.dto.AgenteRequest;
import com.example.continuum_control.dto.AgenteResponse;
import com.example.continuum_control.exception.ConflitoException;
import com.example.continuum_control.exception.NaoEncontradoException;
import com.example.continuum_control.model.entity.Agente;
import com.example.continuum_control.repository.AgenteRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AgenteService {
    private final AgenteRepository agenteRepository;

    public AgenteService(AgenteRepository agenteRepository) {
        this.agenteRepository = agenteRepository;
    }

    public AgenteResponse criar(AgenteRequest agenteRequest) {
        if(agenteRepository.existsByCodigo(agenteRequest.codigo())){
            throw new ConflitoException("Ja existe agente com o codigo informado");
        }

        Agente agente = new Agente(
                agenteRequest.nome(),
                agenteRequest.codigo(),
                agenteRequest.especialidade()
        );
        Agente salvo = agenteRepository.save(agente);

        return AgenteResponse.de(salvo);
    }

    public AgenteResponse buscar(Long id) {
        Agente agente = agenteRepository.findById(id)
                .orElseThrow(() -> new NaoEncontradoException("Agente com id " + id + " nao encontrado."));
        return AgenteResponse.de(agente);
    }

    public List<AgenteResponse> listarTodos() {
        return agenteRepository.findAll()
                .stream()
                .map(AgenteResponse::de)
                .toList();
    }

    public AgenteResponse editar(AgenteRequest agenteRequest, Long id) {
        Agente agente = agenteRepository.findById(id)
                .orElseThrow(() -> new NaoEncontradoException("Agente com id " + id + " nao encontrado."));

        if(agenteRepository.existsByCodigoAndIdNot(agenteRequest.codigo(), id)){
            throw new ConflitoException("Ja existe agente com o codigo informado");
        }

        agente.setNome(agenteRequest.nome());
        agente.setCodigo(agenteRequest.codigo());
        agente.setEspecialidade(agenteRequest.especialidade());

        Agente salvo = agenteRepository.save(agente);

        return AgenteResponse.de(salvo);
    }
}

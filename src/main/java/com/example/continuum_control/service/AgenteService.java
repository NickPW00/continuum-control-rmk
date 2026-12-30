package com.example.continuum_control.service;

import com.example.continuum_control.dto.AgenteRequest;
import com.example.continuum_control.dto.AgenteResponse;
import com.example.continuum_control.dto.NovaSituacaoRequest;
import com.example.continuum_control.exception.ConflitoException;
import com.example.continuum_control.exception.NaoEncontradoException;
import com.example.continuum_control.model.entity.Agente;
import com.example.continuum_control.model.enums.agente.EspecialidadeAgente;
import com.example.continuum_control.model.enums.agente.SituacaoAgente;
import com.example.continuum_control.repository.AgenteRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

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

    public List<AgenteResponse> listarTodos(EspecialidadeAgente especialidade, SituacaoAgente situacao) {
        List<Agente> agentes;
        if (situacao != null && especialidade != null){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Use um filtro por vez.");
        }
        if (especialidade != null){
            agentes = agenteRepository.findByEspecialidade(especialidade);
        } else if (situacao != null){
            agentes = agenteRepository.findBySituacao(situacao);
        } else {
            agentes = agenteRepository.findAll();
        }

        return agentes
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

    public AgenteResponse alterarSituacao(NovaSituacaoRequest novaSituacao, Long id){
        Agente agente = agenteRepository.findById(id)
                .orElseThrow(() -> new NaoEncontradoException("Agente com id " + id + " nao encontrado."));

        boolean isQualquerMudancaComEmMissao = agente.getSituacao() == SituacaoAgente.EM_MISSAO || novaSituacao.situacao() == SituacaoAgente.EM_MISSAO;

        if (isQualquerMudancaComEmMissao){
            throw new ConflitoException("Agente só entra e sai do estado atual ou desejado por missão.");
        }

        agente.setSituacao(novaSituacao.situacao());
        Agente salvo = agenteRepository.save(agente);
        return AgenteResponse.de(salvo);
    }

    public void remover(Long id){
        if(!agenteRepository.existsById(id)){
            throw new NaoEncontradoException("Agente com id " + id + " nao encontrado.");
        }
        agenteRepository.deleteById(id);
    }
}

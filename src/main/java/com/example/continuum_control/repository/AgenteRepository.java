package com.example.continuum_control.repository;

import com.example.continuum_control.model.entity.Agente;
import com.example.continuum_control.model.enums.agente.EspecialidadeAgente;
import com.example.continuum_control.model.enums.agente.SituacaoAgente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AgenteRepository extends JpaRepository<Agente, Long> {

    boolean existsByCodigo(String codigo);

    boolean existsByCodigoAndIdNot(String codigo, Long id);

    List<Agente> findBySituacao(SituacaoAgente situacao);

    List<Agente> findByEspecialidade(EspecialidadeAgente especialidade);
}

package com.api.volta_desk_2.demo.services;

import java.time.Instant;
import java.util.List;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.api.volta_desk_2.demo.dto.OcorrenciaDTO;
import com.api.volta_desk_2.demo.entities.Funcionario;
import com.api.volta_desk_2.demo.entities.Moto;
import com.api.volta_desk_2.demo.entities.Ocorrencia;
import com.api.volta_desk_2.demo.entities.enums.StatusOcorrencia;
import com.api.volta_desk_2.demo.repositories.FuncionarioRepository;
import com.api.volta_desk_2.demo.repositories.MotoRepository;
import com.api.volta_desk_2.demo.repositories.OcorrenciaRepository;
import com.api.volta_desk_2.demo.services.exceptions.DatabaseException;
import com.api.volta_desk_2.demo.services.exceptions.BusinessException;
import com.api.volta_desk_2.demo.services.exceptions.ResourceNotFoundException;

@Service
public class OcorrenciaService {

    private final OcorrenciaRepository repository;
    private final FuncionarioRepository funcionarioRepository;
    private final MotoRepository motoRepository;

    public OcorrenciaService(
            OcorrenciaRepository repository,
            FuncionarioRepository funcionarioRepository,
            MotoRepository motoRepository) {
        this.repository = repository;
        this.funcionarioRepository = funcionarioRepository;
        this.motoRepository = motoRepository;
    }

    @Transactional(readOnly = true)
    public List<Ocorrencia> findAll() {
        return repository.findAll();
    }

    @Transactional(readOnly = true)
    public Ocorrencia findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(id));
    }

    @Transactional
    public Ocorrencia insert(OcorrenciaDTO dto) {
        Ocorrencia obj = new Ocorrencia(
                null, dto.titulo(), dto.descricao(), dto.localizacao(), null, null);
        obj.setId(null);
        obj.setDataAbertura(Instant.now());
        obj.setDataFechamento(null);
        obj.setStatus(StatusOcorrencia.ABERTA);
        return repository.save(obj);
    }

    @Transactional
    public Ocorrencia update(Long id, OcorrenciaDTO dto) {
        Ocorrencia entity = findById(id);
        entity.setTitulo(dto.titulo());
        entity.setDescricao(dto.descricao());
        entity.setLocalizacao(dto.localizacao());
        return repository.save(entity);
    }

    @Transactional
    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException(id);
        }
        try {
            repository.deleteById(id);
            repository.flush();
        } catch (DataIntegrityViolationException e) {
            throw new DatabaseException("Violacao de integridade referencial");
        }
    }

    @Transactional
    public Ocorrencia atribuirTecnico(Long ocorrenciaId, Long funcionarioId) {
        Ocorrencia ocorrencia = findById(ocorrenciaId);
        Funcionario funcionario = funcionarioRepository.findById(funcionarioId)
                .orElseThrow(() -> new ResourceNotFoundException(funcionarioId));

        ocorrencia.getFuncionarios().add(funcionario);
        if (ocorrencia.getStatus() == StatusOcorrencia.ABERTA) {
            ocorrencia.setStatus(StatusOcorrencia.ATRIBUIDA);
        }
        return repository.save(ocorrencia);
    }

    @Transactional
    public Ocorrencia vincularMoto(Long ocorrenciaId, Long motoId) {
        Ocorrencia ocorrencia = findById(ocorrenciaId);
        Moto moto = motoRepository.findById(motoId)
                .orElseThrow(() -> new ResourceNotFoundException(motoId));

        if (Boolean.FALSE.equals(moto.getDisponivel())) {
            throw new BusinessException("Moto indisponivel para alocacao");
        }
        moto.setDisponivel(false);
        motoRepository.save(moto);
        ocorrencia.getMotos().add(moto);
        return repository.save(ocorrencia);
    }

    @Transactional
    public Ocorrencia atualizarStatus(Long id, StatusOcorrencia status) {
        Ocorrencia ocorrencia = findById(id);
        ocorrencia.setStatus(status);
        ocorrencia.setDataFechamento(
                status == StatusOcorrencia.CONCLUIDA || status == StatusOcorrencia.CANCELADA
                        ? Instant.now()
                        : null);
        if (status == StatusOcorrencia.CONCLUIDA || status == StatusOcorrencia.CANCELADA) {
            for (Moto moto : ocorrencia.getMotos()) {
                moto.setDisponivel(true);
                motoRepository.save(moto);
            }
        }
        return repository.save(ocorrencia);
    }
}

package com.api.volta_desk_2.demo.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.api.volta_desk_2.demo.dto.FuncionarioDTO;
import com.api.volta_desk_2.demo.entities.Chefe;
import com.api.volta_desk_2.demo.entities.Funcionario;
import com.api.volta_desk_2.demo.repositories.ChefeRepository;
import com.api.volta_desk_2.demo.repositories.FuncionarioRepository;
import com.api.volta_desk_2.demo.services.exceptions.DatabaseException;
import com.api.volta_desk_2.demo.services.exceptions.ResourceNotFoundException;

@Service
public class FuncionarioService {

@Autowired
private FuncionarioRepository repository;

@Autowired
private ChefeRepository chefeRepository;

public List<Funcionario> findAll() {
return repository.findAll();
}

public Funcionario findById(Long id) {
Optional<Funcionario> obj = repository.findById(id);
return obj.orElseThrow(() -> new ResourceNotFoundException(id));
}

@Transactional
public Funcionario insert(FuncionarioDTO dto) {
Funcionario obj = new Funcionario(null, dto.nome(), dto.matricula(), dto.especialidade(), null);
obj.setId(null);
if (dto.chefeId() != null) {
Chefe chefe = chefeRepository.findById(dto.chefeId())
.orElseThrow(() -> new ResourceNotFoundException(dto.chefeId()));
obj.setChefe(chefe);
}
return repository.save(obj);
}

@Transactional
public Funcionario update(Long id, FuncionarioDTO dto) {
Funcionario entity = findById(id);
entity.setNome(dto.nome());
entity.setMatricula(dto.matricula());
entity.setEspecialidade(dto.especialidade());
if (dto.chefeId() != null) {
Chefe chefe = chefeRepository.findById(dto.chefeId())
.orElseThrow(() -> new ResourceNotFoundException(dto.chefeId()));
entity.setChefe(chefe);
}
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
}

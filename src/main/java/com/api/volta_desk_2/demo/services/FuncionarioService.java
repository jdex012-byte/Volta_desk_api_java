package com.api.volta_desk_2.demo.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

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
public Funcionario insert(Funcionario obj) {
obj.setId(null);
if (obj.getChefe() != null && obj.getChefe().getId() != null) {
Chefe chefe = chefeRepository.findById(obj.getChefe().getId())
.orElseThrow(() -> new ResourceNotFoundException(obj.getChefe().getId()));
obj.setChefe(chefe);
}
return repository.save(obj);
}

@Transactional
public Funcionario update(Long id, Funcionario obj) {
Funcionario entity = findById(id);
entity.setNome(obj.getNome());
entity.setMatricula(obj.getMatricula());
entity.setEspecialidade(obj.getEspecialidade());
if (obj.getChefe() != null && obj.getChefe().getId() != null) {
Chefe chefe = chefeRepository.findById(obj.getChefe().getId())
.orElseThrow(() -> new ResourceNotFoundException(obj.getChefe().getId()));
entity.setChefe(chefe);
} else {
entity.setChefe(null);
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

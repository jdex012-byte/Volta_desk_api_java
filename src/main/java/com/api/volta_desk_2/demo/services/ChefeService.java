package com.api.volta_desk_2.demo.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.api.volta_desk_2.demo.dto.ChefeDTO;
import com.api.volta_desk_2.demo.entities.Chefe;
import com.api.volta_desk_2.demo.repositories.ChefeRepository;
import com.api.volta_desk_2.demo.services.exceptions.DatabaseException;
import com.api.volta_desk_2.demo.services.exceptions.ResourceNotFoundException;

@Service
public class ChefeService {

@Autowired
private ChefeRepository repository;

public List<Chefe> findAll() {
return repository.findAll();
}

public Chefe findById(Long id) {
Optional<Chefe> obj = repository.findById(id);
return obj.orElseThrow(() -> new ResourceNotFoundException(id));
}

@Transactional
public Chefe insert(ChefeDTO dto) {
Chefe obj = new Chefe(null, dto.nome(), dto.email(), dto.telefone());
obj.setId(null);
return repository.save(obj);
}

@Transactional
public Chefe update(Long id, ChefeDTO dto) {
Chefe entity = findById(id);
entity.setNome(dto.nome());
entity.setEmail(dto.email());
entity.setTelefone(dto.telefone());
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

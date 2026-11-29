package com.api.volta_desk_2.demo.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.api.volta_desk_2.demo.entities.Moto;
import com.api.volta_desk_2.demo.repositories.MotoRepository;
import com.api.volta_desk_2.demo.services.exceptions.DatabaseException;
import com.api.volta_desk_2.demo.services.exceptions.ResourceNotFoundException;

@Service
public class MotoService {

@Autowired
private MotoRepository repository;

public List<Moto> findAll() {
return repository.findAll();
}

public Moto findById(Long id) {
Optional<Moto> obj = repository.findById(id);
return obj.orElseThrow(() -> new ResourceNotFoundException(id));
}

@Transactional
public Moto insert(Moto obj) {
obj.setId(null);
return repository.save(obj);
}

@Transactional
public Moto update(Long id, Moto obj) {
Moto entity = findById(id);
entity.setPlaca(obj.getPlaca());
entity.setModelo(obj.getModelo());
entity.setAno(obj.getAno());
entity.setDisponivel(obj.getDisponivel());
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

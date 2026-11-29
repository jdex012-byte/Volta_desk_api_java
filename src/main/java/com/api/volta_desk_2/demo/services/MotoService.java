package com.api.volta_desk_2.demo.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.api.volta_desk_2.demo.dto.MotoDTO;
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
public Moto insert(MotoDTO dto) {
Moto obj = new Moto(null, dto.placa(), dto.modelo(), dto.ano(), dto.disponivel());
obj.setId(null);
return repository.save(obj);
}

@Transactional
public Moto update(Long id, MotoDTO dto) {
Moto entity = findById(id);
entity.setPlaca(dto.placa());
entity.setModelo(dto.modelo());
entity.setAno(dto.ano());
entity.setDisponivel(dto.disponivel());
return repository.save(entity);
}

public List<Moto> findDisponiveis() {
return repository.findByDisponivelTrue();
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

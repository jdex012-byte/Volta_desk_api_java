package com.api.volta_desk_2.demo.controllers;

import java.net.URI;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.api.volta_desk_2.demo.dto.MotoDTO;
import com.api.volta_desk_2.demo.entities.Moto;
import com.api.volta_desk_2.demo.services.MotoService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/motos")
public class MotoController {

    private final MotoService service;

    public MotoController(MotoService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<Moto>> findAll() {
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/disponiveis")
    public ResponseEntity<List<Moto>> findDisponiveis() {
        return ResponseEntity.ok(service.findDisponiveis());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Moto> findById(@PathVariable Long id) {
        return ResponseEntity.ok(service.findById(id));
    }

    @PostMapping
    public ResponseEntity<Moto> insert(@Valid @RequestBody MotoDTO moto) {
        Moto saved = service.insert(moto);
        URI uri = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}")
                .buildAndExpand(saved.getId()).toUri();
        return ResponseEntity.created(uri).body(saved);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Moto> update(@PathVariable Long id, @Valid @RequestBody MotoDTO moto) {
        return ResponseEntity.ok(service.update(id, moto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}

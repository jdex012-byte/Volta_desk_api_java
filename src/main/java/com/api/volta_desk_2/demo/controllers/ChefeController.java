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

import com.api.volta_desk_2.demo.dto.ChefeDTO;
import com.api.volta_desk_2.demo.entities.Chefe;
import com.api.volta_desk_2.demo.services.ChefeService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/chefes")
public class ChefeController {

    private final ChefeService service;

    public ChefeController(ChefeService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<Chefe>> findAll() {
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Chefe> findById(@PathVariable Long id) {
        return ResponseEntity.ok(service.findById(id));
    }

    @PostMapping
    public ResponseEntity<Chefe> insert(@Valid @RequestBody ChefeDTO chefe) {
        Chefe saved = service.insert(chefe);
        URI uri = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}")
                .buildAndExpand(saved.getId()).toUri();
        return ResponseEntity.created(uri).body(saved);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Chefe> update(@PathVariable Long id, @Valid @RequestBody ChefeDTO chefe) {
        return ResponseEntity.ok(service.update(id, chefe));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}

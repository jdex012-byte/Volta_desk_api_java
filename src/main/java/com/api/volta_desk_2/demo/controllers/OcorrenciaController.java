package com.api.volta_desk_2.demo.controllers;

import java.net.URI;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.api.volta_desk_2.demo.dto.OcorrenciaDTO;
import com.api.volta_desk_2.demo.entities.Ocorrencia;
import com.api.volta_desk_2.demo.entities.enums.StatusOcorrencia;
import com.api.volta_desk_2.demo.services.OcorrenciaService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/ocorrencias")
public class OcorrenciaController {

    private final OcorrenciaService service;

    public OcorrenciaController(OcorrenciaService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<Ocorrencia>> findAll() {
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Ocorrencia> findById(@PathVariable Long id) {
        return ResponseEntity.ok(service.findById(id));
    }

    @PostMapping
    public ResponseEntity<Ocorrencia> insert(@Valid @RequestBody OcorrenciaDTO ocorrencia) {
        Ocorrencia saved = service.insert(ocorrencia);
        URI uri = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}")
                .buildAndExpand(saved.getId()).toUri();
        return ResponseEntity.created(uri).body(saved);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Ocorrencia> update(
            @PathVariable Long id, @Valid @RequestBody OcorrenciaDTO ocorrencia) {
        return ResponseEntity.ok(service.update(id, ocorrencia));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{id}/tecnicos/{funcionarioId}")
    public ResponseEntity<Ocorrencia> atribuirTecnico(
            @PathVariable Long id, @PathVariable Long funcionarioId) {
        return ResponseEntity.ok(service.atribuirTecnico(id, funcionarioId));
    }

    @PostMapping("/{id}/motos/{motoId}")
    public ResponseEntity<Ocorrencia> vincularMoto(
            @PathVariable Long id, @PathVariable Long motoId) {
        return ResponseEntity.ok(service.vincularMoto(id, motoId));
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<Ocorrencia> atualizarStatus(
            @PathVariable Long id, @RequestParam StatusOcorrencia status) {
        return ResponseEntity.ok(service.atualizarStatus(id, status));
    }
}

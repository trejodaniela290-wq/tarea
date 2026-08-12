package com.example.cvapi.controller;

import com.example.cvapi.model.Habilidad;
import com.example.cvapi.service.CvStorageService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/habilidades")
public class HabilidadController {

    private final CvStorageService storageService;

    public HabilidadController(CvStorageService storageService) {
        this.storageService = storageService;
    }

    // CREATE
    @PostMapping
    public ResponseEntity<?> create(@RequestBody Habilidad habilidad) throws IOException {
        Habilidad creada = storageService.createHabilidad(habilidad);
        return ResponseEntity.status(HttpStatus.CREATED).body(creada);
    }

    // READ (todas)
    @GetMapping
    public ResponseEntity<List<Habilidad>> getAll() {
        return ResponseEntity.ok(storageService.getAllHabilidades());
    }

    // READ (una)
    @GetMapping("/{id}")
    public ResponseEntity<?> getOne(@PathVariable int id) {
        return storageService.getHabilidad(id)
                .<ResponseEntity<?>>map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body("No existe la habilidad " + id));
    }

    // UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable int id, @RequestBody Habilidad datos) throws IOException {
        return storageService.updateHabilidad(id, datos)
                .<ResponseEntity<?>>map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body("No existe la habilidad " + id));
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable int id) throws IOException {
        boolean eliminado = storageService.deleteHabilidad(id);
        if (eliminado) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No existe la habilidad " + id);
    }
}

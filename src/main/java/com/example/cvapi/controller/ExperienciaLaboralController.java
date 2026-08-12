package com.example.cvapi.controller;

import com.example.cvapi.model.ExperienciaLaboral;
import com.example.cvapi.service.CvStorageService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/experiencia-laboral")
public class ExperienciaLaboralController {

    private final CvStorageService storageService;

    public ExperienciaLaboralController(CvStorageService storageService) {
        this.storageService = storageService;
    }

    // CREATE
    @PostMapping
    public ResponseEntity<?> create(@RequestBody ExperienciaLaboral experiencia) throws IOException {
        ExperienciaLaboral creada = storageService.createExperiencia(experiencia);
        return ResponseEntity.status(HttpStatus.CREATED).body(creada);
    }

    // READ (todas)
    @GetMapping
    public ResponseEntity<List<ExperienciaLaboral>> getAll() {
        return ResponseEntity.ok(storageService.getAllExperiencia());
    }

    // READ (una)
    @GetMapping("/{id}")
    public ResponseEntity<?> getOne(@PathVariable int id) {
        return storageService.getExperiencia(id)
                .<ResponseEntity<?>>map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body("No existe la experiencia " + id));
    }

    // UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable int id, @RequestBody ExperienciaLaboral datos) throws IOException {
        return storageService.updateExperiencia(id, datos)
                .<ResponseEntity<?>>map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body("No existe la experiencia " + id));
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable int id) throws IOException {
        boolean eliminado = storageService.deleteExperiencia(id);
        if (eliminado) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No existe la experiencia " + id);
    }
}

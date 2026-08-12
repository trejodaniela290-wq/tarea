package com.example.cvapi.controller;

import com.example.cvapi.model.Cuatrimestre;
import com.example.cvapi.service.CvStorageService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/cuatrimestres")
public class CuatrimestreController {

    private final CvStorageService storageService;

    public CuatrimestreController(CvStorageService storageService) {
        this.storageService = storageService;
    }

    // CREATE
    @PostMapping
    public ResponseEntity<?> create(@Valid @RequestBody Cuatrimestre cuatrimestre) {
        try {
            Cuatrimestre creado = storageService.createCuatrimestre(cuatrimestre);
            return ResponseEntity.status(HttpStatus.CREATED).body(creado);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(e.getMessage());
        } catch (IOException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error guardando datos: " + e.getMessage());
        }
    }

    // READ (todos)
    @GetMapping
    public ResponseEntity<List<Cuatrimestre>> getAll() {
        return ResponseEntity.ok(storageService.getAllCuatrimestres());
    }

    // READ (uno)
    @GetMapping("/{numero}")
    public ResponseEntity<?> getOne(@PathVariable int numero) {
        return storageService.getCuatrimestre(numero)
                .<ResponseEntity<?>>map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body("No existe el cuatrimestre " + numero));
    }

    // UPDATE
    @PutMapping("/{numero}")
    public ResponseEntity<?> update(@PathVariable int numero, @Valid @RequestBody Cuatrimestre datos) {
        try {
            return storageService.updateCuatrimestre(numero, datos)
                    .<ResponseEntity<?>>map(ResponseEntity::ok)
                    .orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND)
                            .body("No existe el cuatrimestre " + numero));
        } catch (IOException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error guardando datos: " + e.getMessage());
        }
    }

    // DELETE
    @DeleteMapping("/{numero}")
    public ResponseEntity<?> delete(@PathVariable int numero) {
        try {
            boolean eliminado = storageService.deleteCuatrimestre(numero);
            if (eliminado) {
                return ResponseEntity.noContent().build();
            }
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No existe el cuatrimestre " + numero);
        } catch (IOException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error guardando datos: " + e.getMessage());
        }
    }
}

package com.example.cvapi.controller;

import com.example.cvapi.model.DatosPersonales;
import com.example.cvapi.service.CvStorageService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;

@RestController
@RequestMapping("/api/datos-personales")
public class DatosPersonalesController {

    private final CvStorageService storageService;

    public DatosPersonalesController(CvStorageService storageService) {
        this.storageService = storageService;
    }

    @GetMapping
    public ResponseEntity<DatosPersonales> get() {
        return ResponseEntity.ok(storageService.getDatosPersonales());
    }

    @PutMapping
    public ResponseEntity<DatosPersonales> update(@RequestBody DatosPersonales datosPersonales) throws IOException {
        return ResponseEntity.ok(storageService.updateDatosPersonales(datosPersonales));
    }
}

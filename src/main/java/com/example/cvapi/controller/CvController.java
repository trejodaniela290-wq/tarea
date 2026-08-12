package com.example.cvapi.controller;

import com.example.cvapi.model.CvData;
import com.example.cvapi.service.CvStorageService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/cv")
public class CvController {

    private final CvStorageService storageService;

    public CvController(CvStorageService storageService) {
        this.storageService = storageService;
    }


    @GetMapping
    public ResponseEntity<?> get(@RequestParam(required = false) String seccion) {
        if (seccion == null || seccion.isBlank()) {
            CvData cv = storageService.getCvCompleto();
            return ResponseEntity.ok(cv);
        }
        Object resultado = storageService.getSeccion(seccion);
        if (resultado == null) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Sección desconocida: " + seccion +
                            ". Usa: datosPersonales, cuatrimestres, habilidades o experienciaLaboral");
        }
        return ResponseEntity.ok(resultado);
    }
}

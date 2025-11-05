package org.example.controller;

import org.example.models.CalculoRequest;
import org.example.models.CalculoResponse;
import org.example.OportunidadeEstudo;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/bolsas")
public class OportunidadeController {

    private final OportunidadeEstudo service = new OportunidadeEstudo();

    @PostMapping("/calcular")
    public ResponseEntity<CalculoResponse> calcular(@Valid @RequestBody CalculoRequest req) {
        double resultado = service.calcularBolsa(
                req.getRendaMensal(),
                req.getNota(),
                req.getCurso()
        );
        return ResponseEntity.ok(new CalculoResponse(resultado));
    }
}
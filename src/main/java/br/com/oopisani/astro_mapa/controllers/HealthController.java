package br.com.oopisani.astro_mapa.controllers.docs;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/health")
public class HealthController {

    @GetMapping
    public ResponseEntity<Map<String, String>> health() {
        // Map.of("status", "OK"): vira {"status":"OK"}
        // atalho prático para evitar ter que escrever new ResponseEntity<>(dados, HttpStatus.OK)
        return ResponseEntity.ok(Map.of("status","OK"));
    }
}

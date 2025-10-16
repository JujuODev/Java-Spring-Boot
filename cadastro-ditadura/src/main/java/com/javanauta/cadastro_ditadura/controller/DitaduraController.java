package com.javanauta.cadastro_ditadura.controller; // Correct package for a controller

import com.javanauta.cadastro_ditadura.business.DitaduraService;
import com.javanauta.cadastro_ditadura.infrastructure.entitys.Ditadura;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/ditadura") // Base path for all endpoints in this controller
public class DitaduraController {

    private final DitaduraService ditaduraService;

    // Dependency Injection of the service
    public DitaduraController(DitaduraService ditaduraService) {
        this.ditaduraService = ditaduraService;
    }

    @PostMapping
    public ResponseEntity<Void> salvarDitadura(@RequestBody Ditadura ditadura) {
        ditaduraService.salvarDitadura(ditadura);
        return new ResponseEntity<>(HttpStatus.CREATED);
    }

    @GetMapping("/buscar") // Changed from @GetMapping
    public ResponseEntity<Ditadura> buscarDitaduraPorNome(@RequestParam("nome") String nome) {
        return ResponseEntity.ok(ditaduraService.buscarDitaduraPorNome(nome));
    }

    @GetMapping
    public ResponseEntity<List<Ditadura>> listarTodos() {
        return ResponseEntity.ok(ditaduraService.listarTodosMisseis());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Void> atualizarDitadura(@PathVariable("id") Integer id, @RequestBody Ditadura ditadura) {
        ditaduraService.atualizarDitaduraPorId(id, ditadura);
        return new ResponseEntity<>(HttpStatus.OK);
    }

    @DeleteMapping
    public ResponseEntity<Void> deletarDitaduraPorNome(@RequestParam("nome") String nome) {
        ditaduraService.deletarDitaduraPorNome(nome);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
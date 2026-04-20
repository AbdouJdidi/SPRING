package com.tp2.tp2_Spring.controller;

import com.tp2.tp2_Spring.entity.Bloc;
import com.tp2.tp2_Spring.repository.BlocRepository;

import org.springframework.web.bind.annotation.*;

import java.util.List;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/blocs")
@Tag(name = "Bloc API", description = "Gestion des blocs")
public class BlocController {

    private final BlocRepository blocRepository;

    public BlocController(BlocRepository blocRepository) {
        this.blocRepository = blocRepository;
    }

    @Operation(summary = "Get all blocs")
    @GetMapping
    public List<Bloc> getAllBlocs() {
        return blocRepository.findAll();
    }

    @Operation(summary = "Get bloc by ID")
    @GetMapping("/{id}")
    public Bloc getBlocById(@PathVariable Long id) {
        return blocRepository.findById(id).orElse(null);
    }

    @Operation(summary = "Create new bloc")
    @PostMapping
    public Bloc createBloc(@RequestBody Bloc bloc) {
        return blocRepository.save(bloc);
    }

    @Operation(summary = "Update bloc")
    @PutMapping("/{id}")
    public Bloc updateBloc(@PathVariable Long id, @RequestBody Bloc bloc) {
        bloc.setIdBloc(id);
        return blocRepository.save(bloc);
    }

    @Operation(summary = "Delete bloc")
    @DeleteMapping("/{id}")
    public void deleteBloc(@PathVariable Long id) {
        blocRepository.deleteById(id);
    }
}
package com.tp2.tp2_Spring.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tp2.tp2_Spring.entity.Foyer;
import com.tp2.tp2_Spring.repository.FoyerRepository;

@RestController
@RequestMapping("/api/foyers")
public class FoyerController {

    private final FoyerRepository foyerRepository;

    public FoyerController(FoyerRepository foyerRepository) {
        this.foyerRepository = foyerRepository;
    }

    // GET all foyers
    @GetMapping
    public List<Foyer> getAllFoyers() {
        return foyerRepository.findAll();
    }

    // GET by id
    @GetMapping("/{id}")
    public Foyer getFoyerById(@PathVariable Long id) {
        return foyerRepository.findById(id).orElse(null);
    }

    // CREATE
    @PostMapping
    public Foyer createFoyer(@RequestBody Foyer foyer) {
        return foyerRepository.save(foyer);
    }

    // UPDATE
    @PutMapping("/{id}")
    public Foyer updateFoyer(@PathVariable Long id, @RequestBody Foyer foyer) {
        foyer.setIdFoyer(id);
        return foyerRepository.save(foyer);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public void deleteFoyer(@PathVariable Long id) {
        foyerRepository.deleteById(id);
    }
}
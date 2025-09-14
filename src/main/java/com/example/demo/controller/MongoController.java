package com.example.demo.controller;

import java.net.URI;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.demo.model.Person;
import com.example.demo.service.PersonService;

@RestController
@RequestMapping("/mongodb")
public class MongoController {

    private final PersonService service;

    public MongoController(PersonService service) {
        this.service = service;
    }

    // GET /mongodb -> list of ids
    @GetMapping
    public ResponseEntity<List<String>> listIds() {
        return ResponseEntity.ok(service.findAllIds());
    }

    // GET /mongodb/all -> full list (optional helper)
    @GetMapping("/all")
    public ResponseEntity<List<Person>> listAll() {
        return ResponseEntity.ok(service.findAll());
    }

    // GET /mongodb/{id} -> specific
    @GetMapping("/{id}")
    public ResponseEntity<Person> getById(@PathVariable String id) {
        return service.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST /mongodb -> create
    @PostMapping
    public ResponseEntity<Person> create(@RequestBody Person p) {
        Person saved = service.create(p);
        return ResponseEntity
                .created(URI.create("/mongodb/" + saved.getId()))
                .body(saved);
    }

    // PUT /mongodb/{id} -> update
    @PutMapping("/{id}")
    public ResponseEntity<Person> update(@PathVariable String id, @RequestBody Person p) {
        return service.update(id, p)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // DELETE /mongodb -> delete all
    @DeleteMapping
    public ResponseEntity<Void> deleteAll() {
        service.deleteAll();
        return ResponseEntity.noContent().build();
    }

    // DELETE /mongodb/{id} -> delete one
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable String id) {
        boolean removed = service.deleteById(id);
        return removed ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }
}

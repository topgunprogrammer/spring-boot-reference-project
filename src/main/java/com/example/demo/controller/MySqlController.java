package com.example.demo.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.demo.model.MySqlPerson;
import com.example.demo.service.MySqlPersonService;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/mysql/items")
public class MySqlController {

    private final MySqlPersonService service;

    public MySqlController(MySqlPersonService service) {
        this.service = service;
    }

    // GET /mysql -> list of ids
    @GetMapping
    public ResponseEntity<List<Long>> listIds() {
        return ResponseEntity.ok(service.findAllIds());
    }

    // GET /mysql/all -> all rows
    @GetMapping("/all")
    public ResponseEntity<List<MySqlPerson>> listAll() {
        return ResponseEntity.ok(service.findAll());
    }

    // GET /mysql/{id}
    @GetMapping("/{id}")
    public ResponseEntity<MySqlPerson> getById(@PathVariable Long id) {
        return service.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST /mysql
    @PostMapping
    public ResponseEntity<MySqlPerson> create(@RequestBody MySqlPerson p) {
        MySqlPerson saved = service.create(p);
        return ResponseEntity
                .created(URI.create("/mysql/" + saved.getId()))
                .body(saved);
    }

    // PUT /mysql/{id}
    @PutMapping("/{id}")
    public ResponseEntity<MySqlPerson> update(@PathVariable Long id, @RequestBody MySqlPerson p) {
        return service.update(id, p)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // DELETE /mysql
    @DeleteMapping
    public ResponseEntity<Void> deleteAll() {
        service.deleteAll();
        return ResponseEntity.noContent().build();
    }

    // DELETE /mysql/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable Long id) {
        boolean removed = service.deleteById(id);
        return removed ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }
}

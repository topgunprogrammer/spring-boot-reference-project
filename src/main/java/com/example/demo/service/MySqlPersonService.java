package com.example.demo.service;

import org.springframework.stereotype.Service;

import com.example.demo.model.MySqlPerson;
import com.example.demo.repository.MySqlPersonRepository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class MySqlPersonService {

    private final MySqlPersonRepository repo;

    public MySqlPersonService(MySqlPersonRepository repo) {
        this.repo = repo;
    }

    public List<Long> findAllIds() {
        return repo.findAll().stream().map(MySqlPerson::getId).collect(Collectors.toList());
    }

    public List<MySqlPerson> findAll() {
        return repo.findAll();
    }

    public Optional<MySqlPerson> findById(Long id) {
        return repo.findById(id);
    }

    public MySqlPerson create(MySqlPerson p) {
        return repo.save(p);
    }

    public Optional<MySqlPerson> update(Long id, MySqlPerson newData) {
        return repo.findById(id).map(existing -> {
            existing.setName(newData.getName());
            return repo.save(existing);
        });
    }

    public void deleteAll() {
        repo.deleteAll();
    }

    public boolean deleteById(Long id) {
        if (repo.existsById(id)) {
            repo.deleteById(id);
            return true;
        }
        return false;
    }
}

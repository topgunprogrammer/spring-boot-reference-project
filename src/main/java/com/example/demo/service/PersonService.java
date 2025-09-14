package com.example.demo.service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.example.demo.model.Person;
import com.example.demo.repository.PersonRepository;

@Service
public class PersonService {

    private final PersonRepository repo;

    public PersonService(PersonRepository repo) {
        this.repo = repo;
    }

    public List<String> findAllIds() {
        return repo.findAll().stream().map(Person::getId).collect(Collectors.toList());
    }

    public List<Person> findAll() {
        return repo.findAll();
    }

    public Optional<Person> findById(String id) {
        return repo.findById(id);
    }

    public Person create(Person p) {
        // if client gave an id it will use it; else Mongo will generate ObjectId
        return repo.save(p);
    }

    public Optional<Person> update(String id, Person newData) {
        return repo.findById(id).map(existing -> {
            existing.setName(newData.getName());
            return repo.save(existing);
        });
    }

    public void deleteAll() {
        repo.deleteAll();
    }

    public boolean deleteById(String id) {
        if (repo.existsById(id)) {
            repo.deleteById(id);
            return true;
        }
        return false;
    }
}

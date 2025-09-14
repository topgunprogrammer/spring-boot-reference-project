package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.model.MySqlPerson;

public interface MySqlPersonRepository extends JpaRepository<MySqlPerson, Long> {
}

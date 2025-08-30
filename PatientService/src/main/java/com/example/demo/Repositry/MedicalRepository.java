package com.example.demo.Repositry;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entities.Medical;

public interface MedicalRepository extends JpaRepository<Medical, Long> {

}

package com.example.demo.Repositry;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entities.PatientEntity;

public interface PatientRepository extends JpaRepository<PatientEntity, Long> {

}

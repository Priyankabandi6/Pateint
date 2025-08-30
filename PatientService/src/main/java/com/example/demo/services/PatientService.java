package com.example.demo.services;

import java.util.List;

import com.example.demo.Dto.PatientDTO;

public interface PatientService {
	
	PatientDTO savePatient(PatientDTO dto);
    List<PatientDTO> getAllPatients();
    PatientDTO getPatientById(Long id);

}

package com.example.demo.Dto;

import java.time.LocalDate;
import java.util.List;

import lombok.Data;
import lombok.Builder;

@Data
@Builder
public class PatientDTO {
	private Long id;
    private String name;
    private String address;
    private String gender;
    private LocalDate dob;
    private Double weight;
    private Double height;
    private List<MedicalDTO> medicalRecords;

}

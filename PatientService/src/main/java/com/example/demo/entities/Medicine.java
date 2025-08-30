package com.example.demo.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
	@Data
	@AllArgsConstructor
	@NoArgsConstructor
	@Builder
	public class Medicine {

	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    private String name;
	    private Integer quantity;
	    private String time;  // morning / evening / night

	    @ManyToOne
	    @JoinColumn(name = "medical_record_id")
	    private Medical medicalRecord;
	}




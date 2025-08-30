package com.example.demo.Dto;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import com.example.demo.entities.Medicine;
import com.example.demo.entities.PatientEntity;
import jakarta.persistence.CascadeType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
	
public class MedicalDTO {
	
	private Long id;
    private String issue;
    private String doctorName;
    private LocalDateTime treatedAt;
    private LocalDate revisitDate;
   

    @OneToMany(mappedBy = "medicalRecord", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<MedicineDTO> medicines;// ✅ Add this

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getIssue() { return issue; }
    public void setIssue(String issue) { this.issue = issue; }

    public String getDoctorName() { return doctorName; }
    public void setDoctorName(String doctorName) { this.doctorName = doctorName; }

    public LocalDateTime getTreatedAt() { return treatedAt; }
    public void setTreatedAt(LocalDateTime treatedAt) { this.treatedAt = treatedAt; }

    public LocalDate getRevisitDate() { return revisitDate; }
    public void setRevisitDate(LocalDate revisitDate) { this.revisitDate = revisitDate; }

    public List<MedicineDTO> getMedicines() { return medicines; }
    public void setMedicines(List<MedicineDTO> medicines) { this.medicines = medicines; }
    
   
}
	
	


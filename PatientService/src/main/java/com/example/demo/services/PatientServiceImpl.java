package com.example.demo.services;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;
import com.example.demo.Dto.MedicalDTO;
import com.example.demo.Dto.MedicineDTO;
import com.example.demo.Dto.PatientDTO;
import com.example.demo.Repositry.PatientRepository;
import com.example.demo.entities.Medical;
import com.example.demo.entities.Medicine;
import com.example.demo.entities.PatientEntity;
@Service
public class PatientServiceImpl implements PatientService {

    private final PatientRepository repository;

    public PatientServiceImpl(PatientRepository repository) {
        this.repository = repository;
    }

    @Override
    public PatientDTO savePatient(PatientDTO dto) {
        PatientEntity patient = mapToEntity(dto);
        PatientEntity saved = repository.save(patient);
        return mapToDTO(saved);
    }

    @Override
    public List<PatientDTO> getAllPatients() {
        return repository.findAll().stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public PatientDTO getPatientById(Long id) {
        return repository.findById(id)
                .map(this::mapToDTO)
                .orElseThrow(() -> new RuntimeException("Patient not found"));
    }


    private PatientDTO mapToDTO(PatientEntity entity) {
        return PatientDTO.builder()
                .id(entity.getId())
                .name(entity.getName())
                .address(entity.getAddress())
                .gender(entity.getGender())
                .dob(entity.getDob())
                .weight(entity.getWeight())
                .height(entity.getHeight())
                .medicalRecords(entity.getMedicalRecords() != null ?
                        entity.getMedicalRecords().stream().map(this::mapMedicalToDTO).collect(Collectors.toList())
                        : null)
                .build();
    }

    private MedicalDTO mapMedicalToDTO(Medical medical) {
        return MedicalDTO.builder()
                .id(medical.getId())
                .issue(medical.getIssue())
                .doctorName(medical.getDoctorName())
                .treatedAt(medical.getTreatedAt())
                .revisitDate(medical.getRevisitDate())
                .medicines(medical.getMedicines() != null ?
                        medical.getMedicines().stream().map(this::mapMedicineToDTO).collect(Collectors.toList())
                        : null)
                .build();
    }

    private MedicineDTO mapMedicineToDTO(Medicine med) {
        return MedicineDTO.builder()
                .id(med.getId())
                .name(med.getName())
                .quantity(med.getQuantity())
                .time(med.getTime())
                .build();
    }

    private PatientEntity mapToEntity(PatientDTO dto) {
        PatientEntity patient = PatientEntity.builder()
                .id(dto.getId())
                .name(dto.getName())
                .address(dto.getAddress())
                .gender(dto.getGender())
                .dob(dto.getDob())
                .weight(dto.getWeight())
                .height(dto.getHeight())
                .build();

        if (dto.getMedicalRecords() != null) {
            List<Medical> medicals = dto.getMedicalRecords().stream()
                    .map(medicalDTO -> mapMedicalToEntity(medicalDTO, patient))
                    .collect(Collectors.toList());
            patient.setMedicalRecords(medicals);
        }

        return patient;
    }

    private Medical mapMedicalToEntity(MedicalDTO dto, PatientEntity patient) {
        Medical medical = Medical.builder()
                .id(dto.getId())
                .issue(dto.getIssue())
                .doctorName(dto.getDoctorName())
                .treatedAt(dto.getTreatedAt())
                .revisitDate(dto.getRevisitDate())
                .patient(patient)
                .build();

        if (dto.getMedicines() != null) {
            List<Medicine> medicines = dto.getMedicines().stream()
                    .map(medDTO -> mapMedicineToEntity(medDTO, medical))
                    .collect(Collectors.toList());
            medical.setMedicines(medicines);
        }
        return medical;
    }

    private Medicine mapMedicineToEntity(MedicineDTO dto, Medical medical) {
        return Medicine.builder()
                .id(dto.getId())
                .name(dto.getName())
                .quantity(dto.getQuantity())
                .time(dto.getTime())
                .medicalRecord(medical)
                .build();
    }
}
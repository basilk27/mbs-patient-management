package com.mbsystems.mbspatientservice.service;

import com.mbsystems.mbspatientservice.exception.EmailAlreadyExistsException;
import com.mbsystems.mbspatientservice.exception.PatientNotFoundException;
import com.mbsystems.mbspatientservice.functions.PatientMapperFun;
import com.mbsystems.mbspatientservice.model.Patient;
import com.mbsystems.mbspatientservice.model.PatientRequestDTO;
import com.mbsystems.mbspatientservice.model.PatientResponseDTO;
import com.mbsystems.mbspatientservice.repository.PatientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PatientService {

    private final PatientRepository patientRepository;
    private final PatientMapperFun patientMapperFun;

    public List<PatientResponseDTO> getAllPatients() {
        return this.patientRepository.findAll()
                .stream()
                .map(this.patientMapperFun::mapToDTO)
                .toList();
    }

    public PatientResponseDTO createPatient(PatientRequestDTO patientRequestDTO) {
        if (this.patientRepository.existsByEmail(patientRequestDTO.email())) {
            throw new PatientNotFoundException("Email address already exists");
        }

        Patient newPatient = this.patientRepository
                .save(this.patientMapperFun.mapToPatient(patientRequestDTO));

        return this.patientMapperFun.mapToDTO(newPatient);
    }

    public PatientResponseDTO updatePatient(Long id,
                                            PatientRequestDTO patientRequestDTO) {
        Patient patient = this.patientRepository
                .findById(id)
                .orElseThrow(() -> new PatientNotFoundException("Patient not found with ID: " + id));

        if (this.patientRepository
                .existsByEmailAndIdNot(patientRequestDTO.email(), id)) {
            throw new EmailAlreadyExistsException("A patient with this email " + "already exists"
                                                    + patientRequestDTO.email());
        }

        Patient updatedPatient = this.patientRepository
                .save(this.patientMapperFun.updatePatient(patientRequestDTO, patient));

        return this.patientMapperFun.mapToDTO(updatedPatient);
    }

    public void deletePatient(Long id) {
        this.patientRepository.deleteById(id);
    }
}

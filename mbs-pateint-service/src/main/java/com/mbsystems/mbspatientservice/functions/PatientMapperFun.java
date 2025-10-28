package com.mbsystems.mbspatientservice.functions;

import com.mbsystems.mbspatientservice.model.Patient;
import com.mbsystems.mbspatientservice.model.PatientRequestDTO;
import com.mbsystems.mbspatientservice.model.PatientResponseDTO;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.function.BiFunction;
import java.util.function.Function;

@NoArgsConstructor
public class PatientMapperFun {

    private final Function<Patient, PatientResponseDTO> patientToDTO = patient ->
            new PatientResponseDTO(
                    patient.id().toString(),
                    patient.name(),
                    patient.email(),
                    patient.address(),
                    patient.dateOfBirth().toString()
            );

    private final Function<PatientRequestDTO, Patient> dtoToPatient = patientRequestDTO -> {
        return new Patient.Builder()
                .id(null)
                .name(patientRequestDTO.name())
                .address(patientRequestDTO.address())
                .email(patientRequestDTO.email())
                .dateOfBirth(LocalDate.parse(patientRequestDTO.dateOfBirth()))
                .registeredDate(LocalDate.parse(patientRequestDTO.registeredDate()))
                .build();
    };

    private final BiFunction<PatientRequestDTO, Patient, Patient> updatePatient = (dto, currentPatient) ->
            new Patient.Builder()
                    .id(currentPatient.id())
                    .name(dto.name())
                    .address(dto.address())
                    .email(dto.email())
                    .dateOfBirth(LocalDate.parse(dto.dateOfBirth()))
                    .registeredDate(currentPatient.registeredDate())
                    .build();


    public PatientResponseDTO mapToDTO(Patient patient) {
        return this.patientToDTO.apply(patient);
    }

    public Patient mapToPatient(PatientRequestDTO patientRequestDTO) {
        return this.dtoToPatient.apply(patientRequestDTO);
    }

    public Patient updatePatient(PatientRequestDTO patientRequestDTO, Patient currentPatient) {
        return this.updatePatient.apply(patientRequestDTO, currentPatient);
    }

}

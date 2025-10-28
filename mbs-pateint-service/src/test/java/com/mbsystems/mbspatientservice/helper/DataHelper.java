package com.mbsystems.mbspatientservice.helper;

import com.mbsystems.mbspatientservice.functions.PatientMapperFun;
import com.mbsystems.mbspatientservice.model.Patient;
import com.mbsystems.mbspatientservice.model.PatientRequestDTO;
import com.mbsystems.mbspatientservice.model.PatientResponseDTO;
import lombok.RequiredArgsConstructor;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.function.Function;

@RequiredArgsConstructor
public class DataHelper {

    private static final PatientMapperFun patientMapperFun = new PatientMapperFun();
    private static final Function<Patient, PatientRequestDTO> patientToDtoRequest =
            patient -> new PatientRequestDTO(
                    patient.name(),
                    patient.email(),
                    patient.address(),
                    patient.dateOfBirth().toString(),
                    patient.registeredDate().toString()
            );

    public List<Patient> getPatientData() {
        return new ArrayList<>(List.of(
                new Patient.Builder()
                        .id(null)
                        .name("Mike Long")
                        .email("mikelong@yahoo.com")
                        .address("10 Main Street, Boston MA 02345")
                        .dateOfBirth(LocalDate.of(1960,12, 15))
                        .registeredDate(LocalDate.of(2025, 6, 10))
                        .build(),
                new Patient.Builder()
                        .id(null)
                        .name("Basil Long")
                        .email("basillong@yahoo.com")
                        .address("10 Main Street, Boston MA 02345")
                        .dateOfBirth(LocalDate.of(1960,12, 15))
                        .registeredDate(LocalDate.of(2025, 6, 10))
                        .build(),
                new Patient.Builder()
                        .id(null)
                        .name("Dave Long")
                        .email("davelong@yahoo.com")
                        .address("10 Main Street, Boston MA 02345")
                        .dateOfBirth(LocalDate.of(1960,12, 15))
                        .registeredDate(LocalDate.of(2025, 6, 10))
                        .build(),
                new Patient.Builder()
                        .id(null)
                        .name("Tom Long")
                        .email("tomlong@yahoo.com")
                        .address("10 Main Street, Boston MA 02345")
                        .dateOfBirth(LocalDate.of(1960,12, 15))
                        .registeredDate(LocalDate.of(2025, 6, 10))
                        .build(),

                new Patient.Builder()
                        .id(null)
                        .name("Mike King")
                        .email("mikeking@yahoo.com")
                        .address("20 Main Street, Boston MA 02345")
                        .dateOfBirth(LocalDate.of(1960,12, 15))
                        .registeredDate(LocalDate.of(2025, 6, 10))
                        .build(),
                new Patient.Builder()
                        .id(null)
                        .name("Basil King")
                        .email("basilking@yahoo.com")
                        .address("20 Main Street, Boston MA 02345")
                        .dateOfBirth(LocalDate.of(1960,12, 15))
                        .registeredDate(LocalDate.of(2025, 6, 10))
                        .build(),
                new Patient.Builder()
                        .id(null)
                        .name("Dave King")
                        .email("daveking@yahoo.com")
                        .address("20 Main Street, Boston MA 02345")
                        .dateOfBirth(LocalDate.of(1960,12, 15))
                        .registeredDate(LocalDate.of(2025, 6, 10))
                        .build(),
                new Patient.Builder()
                        .id(null)
                        .name("Tom King")
                        .email("tomking@yahoo.com")
                        .address("20 Main Street, Boston MA 02345")
                        .dateOfBirth(LocalDate.of(1960,12, 15))
                        .registeredDate(LocalDate.of(2025, 6, 10))
                        .build()
        ));
    }

    public List<Patient> getPatientDataWithId() {
        return new ArrayList<>(List.of(
                new Patient.Builder()
                        .id(100L)
                        .name("Mike Long")
                        .email("mikelong@yahoo.com")
                        .address("10 Main Street, Boston MA 02345")
                        .dateOfBirth(LocalDate.of(1960,12, 15))
                        .registeredDate(LocalDate.of(2025, 6, 10))
                        .build(),
                new Patient.Builder()
                        .id(110L)
                        .name("Basil Long")
                        .email("basillong@yahoo.com")
                        .address("10 Main Street, Boston MA 02345")
                        .dateOfBirth(LocalDate.of(1960,12, 15))
                        .registeredDate(LocalDate.of(2025, 6, 10))
                        .build(),
                new Patient.Builder()
                        .id(120L)
                        .name("Dave Long")
                        .email("davelong@yahoo.com")
                        .address("10 Main Street, Boston MA 02345")
                        .dateOfBirth(LocalDate.of(1960,12, 15))
                        .registeredDate(LocalDate.of(2025, 6, 10))
                        .build(),
                new Patient.Builder()
                        .id(130L)
                        .name("Tom Long")
                        .email("tomlong@yahoo.com")
                        .address("10 Main Street, Boston MA 02345")
                        .dateOfBirth(LocalDate.of(1960,12, 15))
                        .registeredDate(LocalDate.of(2025, 6, 10))
                        .build(),

                new Patient.Builder()
                        .id(140L)
                        .name("Mike King")
                        .email("mikeking@yahoo.com")
                        .address("20 Main Street, Boston MA 02345")
                        .dateOfBirth(LocalDate.of(1960,12, 15))
                        .registeredDate(LocalDate.of(2025, 6, 10))
                        .build(),
                new Patient.Builder()
                        .id(150L)
                        .name("Basil King")
                        .email("basilking@yahoo.com")
                        .address("20 Main Street, Boston MA 02345")
                        .dateOfBirth(LocalDate.of(1960,12, 15))
                        .registeredDate(LocalDate.of(2025, 6, 10))
                        .build(),
                new Patient.Builder()
                        .id(160L)
                        .name("Dave King")
                        .email("daveking@yahoo.com")
                        .address("20 Main Street, Boston MA 02345")
                        .dateOfBirth(LocalDate.of(1960,12, 15))
                        .registeredDate(LocalDate.of(2025, 6, 10))
                        .build(),
                new Patient.Builder()
                        .id(170L)
                        .name("Tom King")
                        .email("tomking@yahoo.com")
                        .address("20 Main Street, Boston MA 02345")
                        .dateOfBirth(LocalDate.of(1960,12, 15))
                        .registeredDate(LocalDate.of(2025, 6, 10))
                        .build()
        ));
    }

    public List<PatientResponseDTO> patientResponseDTOList() {
        return getPatientDataWithId().stream()
                .map(patientMapperFun::mapToDTO)
                .toList();
    }

    public PatientRequestDTO patientRequestDTO() {
        return getPatientData().stream()
                .findFirst()
                .map(patientToDtoRequest)
                .get();
    }
}

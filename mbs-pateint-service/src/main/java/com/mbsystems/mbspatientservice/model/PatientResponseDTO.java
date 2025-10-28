package com.mbsystems.mbspatientservice.model;

public record PatientResponseDTO(
        String id,
        String name,
        String email,
        String address,
        String dateOfBirth
) {
}

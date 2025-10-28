package com.mbsystems.mbspatientservice.repository;

import com.mbsystems.mbspatientservice.model.Patient;
import org.springframework.data.repository.ListCrudRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface PatientRepository extends ListCrudRepository<Patient, Long> {

    boolean existsByEmail(String email);
    boolean existsByEmailAndIdNot(String email, Long id);
}

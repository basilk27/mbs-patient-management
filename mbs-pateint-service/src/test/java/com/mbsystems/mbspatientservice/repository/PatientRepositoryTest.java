package com.mbsystems.mbspatientservice.repository;

import com.mbsystems.mbspatientservice.helper.DataHelper;
import com.mbsystems.mbspatientservice.model.Patient;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@ActiveProfiles("test")
@Transactional
class PatientRepositoryTest {

    @Autowired
    private PatientRepository patientRepository;
    private List<Patient> patientList;
    private int patientCount;

    @BeforeEach
    void setUp() {
        DataHelper dataHelper = new DataHelper();
        patientList = dataHelper.getPatientData();
        patientCount = patientList.size();
    }

    @AfterEach
    void tearDown() {
        this.patientRepository.deleteAll();
        this.patientList = null;
        patientCount = 0;
    }

    @Test
    void savePatientTest() {
        //given
        var givenName = "John Doe";
        var givenEmail = "johndoe@yahoo.com";
        var aPatient = new Patient.Builder()
                .id(null)
                .name(givenName)
                .email(givenEmail)
                .address("10 Main Street, Boston MA 02345")
                .dateOfBirth(LocalDate.of(1960,12, 15))
                .registeredDate(LocalDate.of(2025, 6, 10))
                .build();

        //when
        Patient patient = this.patientRepository.save(aPatient);

        //then
        assertThat(patient.id()).isNotNull();
        assertThat(patient.name()).isEqualTo(givenName);
        assertThat(patient.email()).isEqualTo(givenEmail);
    }

    @Test
    void findByIdTest() {
        //given
        var givenName = "John Doe";
        var givenEmail = "johndoe@yahoo.com";
        var aPatient = new Patient.Builder()
                .id(null)
                .name(givenName)
                .email(givenName)
                .address("10 Main Street, Boston MA 02345")
                .dateOfBirth(LocalDate.of(1960,12, 15))
                .registeredDate(LocalDate.of(2025, 6, 10))
                .build();


        Patient patient = this.patientRepository.save(aPatient);

        //when
        var result = this.patientRepository.findById(patient.id());

        //then
        if (result.isPresent()) {
            Patient savedResult = result.get();

            assertThat(savedResult.name()).isEqualTo(givenName);
            assertThat(savedResult.email()).isEqualTo(givenEmail);
        }
    }

    @Test
    void findAllTest() {
        //given
        //when
        List<Patient> resultList = this.patientRepository.saveAll(patientList);

        //then
        assertThat(resultList.size()).isEqualTo(patientCount);

    }
        /*
    findAll()
existsByEmail()
update()
delete()
     */

    @Test
    void existsByEmail() {
    }

    @Test
    void existsByEmailAndIdNot() {
    }
}
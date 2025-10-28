package com.mbsystems.mbspatientservice.service;

import com.mbsystems.mbspatientservice.functions.PatientMapperFun;
import com.mbsystems.mbspatientservice.helper.DataHelper;
import com.mbsystems.mbspatientservice.model.Patient;
import com.mbsystems.mbspatientservice.model.PatientRequestDTO;
import com.mbsystems.mbspatientservice.model.PatientResponseDTO;
import com.mbsystems.mbspatientservice.repository.PatientRepository;
import jakarta.validation.constraints.NotBlank;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.BDDMockito.*;
import static org.assertj.core.api.BDDAssertions.then;

@ExtendWith(MockitoExtension.class)
class PatientServiceTest {

    @Mock
    private PatientRepository patientRepository;
    @Mock
    private PatientMapperFun patientMapperFun;
    @InjectMocks
    private PatientService patientService;
    private List<Patient> patientList;
    private List<Patient> patientListWithId;
    private List<PatientResponseDTO> patientResponseDTOList;
    private PatientRequestDTO patientRequestDTO;
    Patient zPatient;
    Patient zPatientUpdate;
    Optional<Patient> optionalPatient;
    PatientResponseDTO patientResponseDTOResult;

    @BeforeEach
    void setUp() {
        DataHelper dataHelper = new DataHelper();
        patientList = dataHelper.getPatientData();
        patientListWithId = dataHelper.getPatientDataWithId();
        patientResponseDTOList = dataHelper.patientResponseDTOList();
        patientRequestDTO = dataHelper.patientRequestDTO();
        zPatient = new Patient.Builder()
                .id(1500L)
                .name("Mark King")
                .email("markking@yahoo.com")
                .address("20 Main Street, Boston MA 02345")
                .dateOfBirth(LocalDate.of(1960,12, 15))
                .registeredDate(LocalDate.of(2025, 6, 10))
                .build();
        zPatientUpdate = new Patient.Builder()
                .id(1500L)
                .name("Mark King")
                .email("markking@yahoo.com")
                .address("44 Main Street, Boston MA 02345")
                .dateOfBirth(LocalDate.of(1960,12, 15))
                .registeredDate(LocalDate.of(2025, 6, 10))
                .build();
        optionalPatient = Optional.of(zPatient);
        patientResponseDTOResult = new PatientResponseDTO(
                zPatientUpdate.id().toString(),
                zPatientUpdate.name(),
                zPatientUpdate.email(),
                zPatientUpdate.address(),
                zPatientUpdate.dateOfBirth().toString());
    }

    @AfterEach
    void tearDown() {
    }

    @Test
    void getAllPatients() {
        //given
        given(patientRepository.findAll()).willReturn(patientListWithId);
        given(patientMapperFun.mapToDTO(any(Patient.class)))
                .willAnswer(invocation -> {
                    Patient patient = invocation.getArgument(0);
                    int index = patientListWithId.indexOf(patient);
                    return patientResponseDTOList.get(index);
                });

        //when
        List<PatientResponseDTO> result = patientService.getAllPatients();

        //then
        then(result).isNotNull();
        then(result.size()).isEqualTo(patientResponseDTOList.size());
        then(result).isEqualTo(patientResponseDTOList);
        verify(patientRepository).findAll();
        verify(patientMapperFun, times(patientList.size())).mapToDTO(any(Patient.class));
    }

    @Test
    void createPatient() {
        //given
        Patient patient = patientList.getFirst();
        Patient patientWithId = patientListWithId.getFirst();
        PatientResponseDTO patientResponseDTO = patientResponseDTOList.getFirst();
        given(patientRepository.existsByEmail(anyString())).willReturn(false);
        given(patientMapperFun.mapToPatient(any(PatientRequestDTO.class))).willReturn(patient);
        given(patientRepository.save(any(Patient.class))).willReturn(patientWithId);
        given(patientMapperFun.mapToDTO(any(Patient.class))).willReturn(patientResponseDTO);

        //when
        PatientResponseDTO result = this.patientService.createPatient(patientRequestDTO);

        //then
        assertThat(result).isNotNull();
        assertThat(result.email()).isEqualTo(patientRequestDTO.email());
        assertThat(result).isEqualTo(patientResponseDTO);


        // Verify interactions
        verify(patientRepository).existsByEmail(patientRequestDTO.email());
        verify(patientMapperFun).mapToPatient(patientRequestDTO);
        verify(patientRepository).save(patient);
        verify(patientMapperFun).mapToDTO(patientWithId);
    }

    @Test
    void updatePatient() {
        //given
        String dateOfBirth = LocalDate.of(1960,12, 15).toString();
        String registeredDate = LocalDate.of(2025, 6, 10).toString();
        PatientRequestDTO zpatientDTO = new PatientRequestDTO("Mark King", "markking@yahoo.com",
                "44 Main Street, Boston MA 02345", dateOfBirth, registeredDate);

        when(patientRepository.findById(1500L)).thenReturn(optionalPatient);
        when(patientRepository.existsByEmailAndIdNot("markking@yahoo.com", 1500L)).thenReturn(false);
        when(patientMapperFun.updatePatient(zpatientDTO, zPatient)).thenReturn(zPatientUpdate);
        when(patientRepository.save(zPatientUpdate)).thenReturn(zPatientUpdate);
        when(patientMapperFun.mapToDTO(zPatientUpdate)).thenReturn(patientResponseDTOResult);

        //when
        PatientResponseDTO result = this.patientService.updatePatient(1500L, zpatientDTO);

        //then
        assertThat(result).isNotNull();
        assertThat(result.email()).isEqualTo(zpatientDTO.email());
        assertThat(result.address()).contains("44");
        assertThat(result).isEqualTo(patientResponseDTOResult);

        // Verify interactions with specific arguments
        verify(patientRepository).findById(1500L);
        verify(patientRepository).existsByEmailAndIdNot("markking@yahoo.com", 1500L);
        verify(patientMapperFun).updatePatient(zpatientDTO, zPatient);
        verify(patientRepository).save(zPatientUpdate);
        verify(patientMapperFun).mapToDTO(zPatientUpdate);
    }

    @Test
    void deletePatient() {
        //given
        Long patientId = 1500L;

        doNothing().when(patientRepository).deleteById(patientId);

        //when
        this.patientService.deletePatient(patientId);

        //then
        verify(patientRepository).deleteById(patientId);
    }
}
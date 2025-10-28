package com.mbsystems.mbspatientservice.config;

import com.mbsystems.mbspatientservice.functions.PatientMapperFun;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class MbsPatientServiceConfig {

    @Bean
    public PatientMapperFun patientMapperFun() {
        return new PatientMapperFun();
    }
}

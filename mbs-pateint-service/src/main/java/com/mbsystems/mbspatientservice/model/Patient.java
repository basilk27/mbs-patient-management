package com.mbsystems.mbspatientservice.model;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

import java.time.LocalDate;

@Table("patient")
public record Patient(
        @Id
        Long id,
        @NotNull
        String name,
        @NotNull
        @Email
        String email,
        @NotNull
        String address,
        @NotNull
        LocalDate dateOfBirth,
        @NotNull
        LocalDate
        registeredDate
) {

    public static class Builder {
        private Long id;
        private String name;
        private String email;
        private String address;
        private LocalDate dateOfBirth;
        private LocalDate registeredDate;

        public Builder id(Long id) {
            this.id = id;

            return this;
        }

        public Builder name(String name) {
            this.name = name;

            return this;
        }

        public Builder email(String email) {
            this.email = email;

            return this;
        }

        public Builder address(String address) {
            this.address = address;

            return this;
        }

        public Builder dateOfBirth(LocalDate dateOfBirth) {
            this.dateOfBirth = dateOfBirth;
            return this;
        }

        public Builder registeredDate(LocalDate registeredDate) {
            this.registeredDate = registeredDate;

            return this;
        }

        public Patient build() {
            return new Patient(id, name, email, address, dateOfBirth, registeredDate);
        }
    }
}

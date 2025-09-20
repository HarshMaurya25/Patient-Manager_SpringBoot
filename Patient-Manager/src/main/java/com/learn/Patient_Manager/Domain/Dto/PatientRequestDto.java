package com.learn.Patient_Manager.Domain.Dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@AllArgsConstructor
@Data
@NoArgsConstructor
public class PatientRequestDto {

    @NotBlank(message = "Name is Require")
    @Size(max = 100 , message = "Name can be 100 letter")
    private String name;

    @Email(message = "Email can be required")
    @NotBlank(message = "Email can be required")
    private String email;

    @NotBlank(message = "Address is Require")
    private String address;

    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate date_of_birth;
}

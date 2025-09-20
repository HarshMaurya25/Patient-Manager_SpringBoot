package com.learn.Patient_Manager.ClassMapper;

import com.learn.Patient_Manager.Domain.Dto.PatientRequestDto;
import com.learn.Patient_Manager.Domain.Dto.PatientResponseDTO;
import com.learn.Patient_Manager.Domain.Entity.Patient;
import lombok.Data;
import org.mapstruct.Mapper;
import org.springframework.context.annotation.Bean;

@Mapper(componentModel = "spring")
public interface PatientMapperResponse {
    public PatientResponseDTO toPatientResponseDTO(Patient patient);

    public Patient toPatient(PatientRequestDto patientRequestDto);
}

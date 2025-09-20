package com.learn.Patient_Manager.Service.Interface;

import com.learn.Patient_Manager.Domain.Dto.PatientResponseDTO;

import java.util.List;

public interface PatientServiceInterface {

    List<PatientResponseDTO> getPatients();
}

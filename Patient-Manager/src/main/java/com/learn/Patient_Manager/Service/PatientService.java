package com.learn.Patient_Manager.Service;

import com.learn.Patient_Manager.ClassMapper.PatientMapperResponse;
import com.learn.Patient_Manager.Domain.Dto.PatientRequestDto;
import com.learn.Patient_Manager.Domain.Dto.PatientResponseDTO;
import com.learn.Patient_Manager.Domain.Entity.Patient;
import com.learn.Patient_Manager.Exception.EmailAlreadyExistsException;
import com.learn.Patient_Manager.Exception.PatientNotFoundException;
import com.learn.Patient_Manager.Repository.PatientRepository;
import com.learn.Patient_Manager.Service.Interface.PatientServiceInterface;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Data
@Service
@AllArgsConstructor
public class PatientService implements PatientServiceInterface {

    private final PatientRepository patientRepository;
    private final PatientMapperResponse patientMapper;

    public List<PatientResponseDTO> getPatients(){
        List<Patient> patients = patientRepository.findAll();

        return patients
                .stream()
                .map(patientMapper::toPatientResponseDTO)
                .toList();
    }

    public PatientResponseDTO getPatientByUUID(UUID uuid){
        Patient patient = patientRepository.getReferenceById(uuid);
        return patientMapper.toPatientResponseDTO(patient);
    }

    public PatientResponseDTO createPatient(PatientRequestDto patientRequestDto){
        if(patientRepository.existsByEmail(patientRequestDto.getEmail())){
            throw new EmailAlreadyExistsException(String.format("Email %s is already Exists" , patientRequestDto.getEmail()));
        }
        Patient patient = patientMapper.toPatient(patientRequestDto);
        patientRepository.save(patient);

        return patientMapper.toPatientResponseDTO(patient);
    }

    public PatientResponseDTO updatePatientByUUID(UUID uuid ,PatientRequestDto patientRequestDto){
        Patient existingPatient = patientRepository.findById(uuid)
                .orElseThrow(() -> new PatientNotFoundException("Patient not found with UUID: " + uuid));

        if (!existingPatient.getEmail().equals(patientRequestDto.getEmail())) {
            boolean emailExists = patientRepository.existsByEmail(patientRequestDto.getEmail());
            if (emailExists) {
                throw new EmailAlreadyExistsException("Email is already in use: " + patientRequestDto.getEmail());
            }
            existingPatient.setEmail(patientRequestDto.getEmail()); // update email
        }

        existingPatient.setName(patientRequestDto.getName());
        existingPatient.setAddress(patientRequestDto.getAddress());
        existingPatient.setEmail(patientRequestDto.getEmail());
        existingPatient.setDate_of_birth(patientRequestDto.getDate_of_birth());

        Patient updatedPatient = patientRepository.save(existingPatient);

        return patientMapper.toPatientResponseDTO(existingPatient);

    }

    public void patientDelete(UUID uuid){
        patientRepository.deleteById(uuid);
    }


}

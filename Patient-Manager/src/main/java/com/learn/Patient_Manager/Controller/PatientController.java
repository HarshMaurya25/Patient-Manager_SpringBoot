package com.learn.Patient_Manager.Controller;

import com.learn.Patient_Manager.Domain.Dto.PatientRequestDto;
import com.learn.Patient_Manager.Domain.Dto.PatientResponseDTO;
import com.learn.Patient_Manager.Service.PatientService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@AllArgsConstructor
@RestController
@RequestMapping("/api/patients")
@Tag(name = "Patient" , description = "Patient manager system")
public class PatientController {

    private final PatientService patientService;

    @GetMapping
    @Operation(summary = "Get All Patient")
    public final ResponseEntity<List<PatientResponseDTO>> getAllPatients(){
        List<PatientResponseDTO> patientResponseDTOS = patientService.getPatients();

        return new ResponseEntity<>( patientResponseDTOS , HttpStatus.OK);
    }

    @PostMapping("/new")
    @Operation(summary = "Create a New Patient ")
    public final ResponseEntity<PatientResponseDTO> newPatient(
            @Valid @RequestBody PatientRequestDto patientRequestDto
            ){
        PatientResponseDTO patientResponseDTO = patientService.createPatient(patientRequestDto);

        return new ResponseEntity<>(patientResponseDTO , HttpStatus.OK);
    }

    @PutMapping("/{uuid}/update")
    @Operation(summary = "UpDate the current patient")
    public final ResponseEntity<PatientResponseDTO> updatePatientByUUID(
            @PathVariable UUID uuid,
            @Valid @RequestBody PatientRequestDto patientRequestDto
    ){
        PatientResponseDTO patientResponseDTO = patientService.updatePatientByUUID(uuid , patientRequestDto);

        return ResponseEntity.ok().body(patientResponseDTO);
    }

    @DeleteMapping("/{uuid}")
    @Operation(summary = "Delete the patient")
    private final ResponseEntity<Void> deleteByUUID(
            @PathVariable UUID uuid
    ){
        patientService.patientDelete(uuid);
        return ResponseEntity.noContent().build();
    }

}

package com.groupWork.hospital_management_Api.users.controllers;

import com.groupWork.hospital_management_Api.users.entities.Patient;
import com.groupWork.hospital_management_Api.users.services.PatientService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@Controller
@RequestMapping("/api/patients")
@RestController
public class PatientController {

    private final PatientService patientService;

    public PatientController(PatientService patientService) {
        this.patientService = patientService;
    }

    @GetMapping
    @Operation(summary = "Get all patients", description = "Retrieve a list of all patients in the system")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Successfully retrieved list of patients"),
            @ApiResponse(responseCode = "404", description = "No patients found")
    })
    public ResponseEntity<List<Patient>> getAllPatients() {
        List<Patient> patients = patientService.getAllPatients();
        return ResponseEntity.ok(patients);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get a patient by ID", description = "Retrieve a patient's details by their unique ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Successfully retrieved patient details"),
            @ApiResponse(responseCode = "404", description = "Patient not found with the provided ID")
    })
    public ResponseEntity<Patient> getPatientById(@PathVariable UUID id) {
        Patient patient = patientService.getPatientById(id);
        return ResponseEntity.ok(patient);
    }

    @PostMapping
    @Operation(summary = "Create a new patient", description = "Add a new patient to the system")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Successfully created patient"),
            @ApiResponse(responseCode = "400", description = "Invalid patient data provided")
    })
    public ResponseEntity<Patient> createPatient(@RequestBody Patient patient) {
        Patient createdPatient = patientService.addPatient(patient);
        return ResponseEntity.ok(createdPatient);
    }


    @PatchMapping("/{id}")
    @Operation(summary = "Update an existing patient", description = "Modify the details of an existing patient")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Successfully updated patient"),
            @ApiResponse(responseCode = "404", description = "Patient not found with the provided ID"),
            @ApiResponse(responseCode = "400", description = "Invalid patient data provided")
    })
    public ResponseEntity<Patient> updatePatient(@PathVariable UUID id, @RequestBody Patient patient) {
        Patient updatedPatient = patientService.updatePatient(id, patient);
        return ResponseEntity.ok(updatedPatient);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a patient", description = "Remove a patient from the system by their unique ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Successfully deleted patient"),
            @ApiResponse(responseCode = "404", description = "Patient not found with the provided ID")
    })
    public ResponseEntity<Void> deletePatient(@PathVariable UUID id) {
        patientService.deletePatient(id);
        return ResponseEntity.noContent().build();
    }

}
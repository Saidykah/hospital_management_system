package com.groupWork.hospital_management_Api.medications;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/medications")
@Controller
public class MedicationController {

    private final MedicationService medicationService;

    public MedicationController(MedicationService medicationService) {
        this.medicationService = medicationService;
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get Medication by ID", description = "Retrieve a medication record by its unique ID.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Successfully retrieved medication"),
            @ApiResponse(responseCode = "404", description = "Medication not found")
    })
    public ResponseEntity<Medications> getMedicationById(@PathVariable UUID id) {
        Medications medication = medicationService.getMedicationById(id);
        return ResponseEntity.ok(medication);
    }

    @PostMapping
    @Operation(summary = "Create Medication", description = "Create a new medication record.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Medication created successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid input data")
    })
    public ResponseEntity<Medications> createMedication(@RequestBody  Medications medication) {
        Medications createdMedication = medicationService.saveMedication(medication);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdMedication);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update Medication", description = "Update an existing medication record by its unique ID.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Medication updated successfully"),
            @ApiResponse(responseCode = "404", description = "Medication not found"),
            @ApiResponse(responseCode = "400", description = "Invalid input data")
    })
    public ResponseEntity<Medications> updateMedication(@PathVariable UUID id, @RequestBody Medications medication) {     Medications updatedMedication = medicationService.updateMedication(id, medication);
        return ResponseEntity.ok(updatedMedication);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete Medication", description = "Delete a medication record by its unique ID.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Medication deleted successfully"),
            @ApiResponse(responseCode = "404", description = "Medication not found")
    })
    public ResponseEntity<Void> deleteMedication(@PathVariable UUID id) {
        medicationService.deleteMedication(id);
        return ResponseEntity.noContent().build();
    }
}

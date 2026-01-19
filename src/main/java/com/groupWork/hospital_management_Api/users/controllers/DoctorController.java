package com.groupWork.hospital_management_Api.users.controllers;

import com.groupWork.hospital_management_Api.users.entities.Doctor;
import com.groupWork.hospital_management_Api.users.services.DoctorService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@Controller
@RestController
@RequestMapping("/api/doctors")
public class DoctorController {

    private final DoctorService doctorService;

    public DoctorController(DoctorService doctorService) {
        this.doctorService = doctorService;
    }

    // Define your endpoints here
    @GetMapping
    public ResponseEntity<List<Doctor>> getAllDoctors() {
        var doctors = doctorService.findAllDoctors();
        return ResponseEntity.ok(doctors);
    }


    @GetMapping("/{id}")
    @Operation(summary = "Get Doctor by ID", description = "Retrieve a doctor's details by their unique ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Successfully retrieved doctor details"),
            @ApiResponse(responseCode = "404", description = "Doctor not found with the provided ID")
    })
    public ResponseEntity<Doctor> getDoctorById(@PathVariable UUID id) {
        var doctor = doctorService.findDoctorById(id);
        return ResponseEntity.ok(doctor);
    }

    @PostMapping
    @Operation(summary = "Create a new Doctor", description = "Add a new doctor to the system")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Successfully created doctor"),
            @ApiResponse(responseCode = "400", description = "Invalid doctor data provided")
    })
    public ResponseEntity<Doctor> createDoctor(@RequestBody Doctor doctor) {
        var newDoctor = doctorService.createDoctor(doctor);
        return ResponseEntity.ok(newDoctor);
    }

    @PatchMapping("/{id}")
    @Operation(summary = "Update an existing Doctor", description = "Modify the details of an existing doctor")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Successfully updated doctor"),
            @ApiResponse(responseCode = "404", description = "Doctor not found with the provided ID"),
            @ApiResponse(responseCode = "400", description = "Invalid doctor data provided")
    })
    public ResponseEntity<Doctor> updateDoctor(@PathVariable UUID id, @RequestBody Doctor doctor) {
        var updatedDoctor = doctorService.updateDoctor(id, doctor);
        return ResponseEntity.ok(updatedDoctor);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a Doctor", description = "Remove a doctor from the system by their unique ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Successfully deleted doctor"),
            @ApiResponse(responseCode = "404", description = "Doctor not found with the provided ID")
    })
    public ResponseEntity<Void> deleteDoctor(@PathVariable UUID id) {
        doctorService.deleteDoctor(id);
        return ResponseEntity.noContent().build();
    }

}

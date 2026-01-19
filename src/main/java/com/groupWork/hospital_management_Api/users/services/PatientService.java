package com.groupWork.hospital_management_Api.users.services;

import com.groupWork.hospital_management_Api.users.entities.Patient;
import com.groupWork.hospital_management_Api.users.repositories.PatientsRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class PatientService {

    private final PatientsRepository patientRepository;

    public PatientService(PatientsRepository patientRepository) {
        this.patientRepository = patientRepository;
    }

    public List<Patient> getAllPatients() {
        return patientRepository.findAll();
    }


    public Patient getPatientById(UUID id) {
        return patientRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Patient with Id " + id + " not found"));
    }

    public Patient addPatient(Patient patient) {
        return patientRepository.save(patient);
    }

    public Patient updatePatient(UUID id, Patient updatedPatient) {
        Patient existingPatient = patientRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Patient with Id " + id + " not found"));

        existingPatient.setFirst_name(updatedPatient.getFirst_name());
        existingPatient.setLast_name(updatedPatient.getLast_name());
        existingPatient.setUsername(updatedPatient.getUsername());
        existingPatient.setEmail(updatedPatient.getEmail());
        existingPatient.setAddress(updatedPatient.getAddress());
        existingPatient.setDiagnosis(updatedPatient.getDiagnosis());
        existingPatient.setDoctor(updatedPatient.getDoctor());
        return patientRepository.save(existingPatient);
    }

    public void deletePatient(UUID id) {
        Patient existingPatient = patientRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Patient with Id " + id + " not found"));
        patientRepository.deleteById(id);
    }

}

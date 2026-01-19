package com.groupWork.hospital_management_Api.medications;

import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class MedicationService {

    private final MedicationRepository medicationRepository;

    public MedicationService(MedicationRepository medicationRepository) {
        this.medicationRepository = medicationRepository;
    }

    public Medications saveMedication(Medications medication) {
        return medicationRepository.save(medication);
    }

    public Medications getMedicationById(UUID id) {
        return medicationRepository.findById(id).orElse(null);
    }

    public Medications updateMedication(UUID id, Medications medication) {
      var existingMedication = this.medicationRepository.findById(id)
              .orElseThrow(() -> new IllegalArgumentException("Medication not found"));

        existingMedication.setName(medication.getName());
        existingMedication.setDosage(medication.getDosage());
        existingMedication.setFrequency(medication.getFrequency());

        return this.medicationRepository.save(existingMedication);
    }

    public void deleteMedication(UUID id) {
        medicationRepository.deleteById(id);
    }
}

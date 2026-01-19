package com.groupWork.hospital_management_Api.users.services;

import com.groupWork.hospital_management_Api.users.entities.Doctor;
import com.groupWork.hospital_management_Api.users.repositories.DoctorRepository;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

//@AllArgsConstructor      // this decorator is used when you prefer lombok
@Service
public class DoctorService {

    // repository object
    private final DoctorRepository doctorRepository;

    //constructor injection
    public DoctorService(DoctorRepository doctorRepository){
        this.doctorRepository = doctorRepository;
    }

    public List<Doctor> findAllDoctors(){
        return this.doctorRepository.findAll();
    }

    public Doctor findDoctorById(UUID id){
        if (id == null ){
            throw  new Error("Id must be provided");
        }
        return this.doctorRepository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException("Doctor with id " +id+ " not found"));
    }


    public Doctor createDoctor(Doctor doctor){
        Doctor newDoctor = this.doctorRepository.save(doctor);
        return  newDoctor;
    }


    public Doctor updateDoctor(UUID id, Doctor doctor){
        var doc = this.doctorRepository.findById(id)
                        .orElseThrow(()->
                                new IllegalArgumentException("Doctor with id " +id+ " not found"));

        doc.setFirstName(doc.getFirstName());
        doc.setLastName(doc.getLastName());
        doc.setUsername(doc.getUsername());
        doc.setPassword(doc.getPassword());
        doc.setPhoneNumber(doc.getPhoneNumber());
        doc.setRole(doc.getRole());
        doc.setSpecialization(doc.getSpecialization());

        return this.doctorRepository.save(doc);
    }


    public void deleteDoctor(UUID id){
        var doc = this.doctorRepository.findById(id)
                .orElseThrow(()->
                        new IllegalArgumentException("Doctor with id " +id+ " not found"));
        this.doctorRepository.deleteById(id);
    }

}

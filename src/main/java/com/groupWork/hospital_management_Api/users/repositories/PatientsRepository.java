package com.groupWork.hospital_management_Api.users.repositories;

import com.groupWork.hospital_management_Api.users.entities.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface PatientsRepository extends JpaRepository<Patient, UUID> {

}

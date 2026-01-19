package com.groupWork.hospital_management_Api.departments;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class DepartmentService {

    private final DepartmentRepository departmentRepository;

    public DepartmentService(DepartmentRepository departmentRepository) {
        this.departmentRepository = departmentRepository;
    }

    public List<Department> getAllDepartments() {
        return this.departmentRepository.findAll();
    }

    public Department addDepartment(Department department){
        Department newDepartment = this.departmentRepository.save(department);
        return newDepartment;
    }

    public Department getDepartmentById(UUID id) {
        return this.departmentRepository.findById(id).orElse(null);
    }

    public Department updateDepartment(UUID id, Department department) {
        Department existingDepartment = this.departmentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Department with Id " + id + " not found"));

        existingDepartment.setDepatment_name(department.getDepatment_name());

        return this.departmentRepository.save(existingDepartment);
    }

    public void deleteDepartment(UUID id) {
        if(!this.departmentRepository.existsById(id)) {
            throw new IllegalArgumentException("Department with Id " + id + " not found");
        }
        this.departmentRepository.deleteById(id);
    }

}

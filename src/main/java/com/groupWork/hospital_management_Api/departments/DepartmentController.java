package com.groupWork.hospital_management_Api.departments;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@Controller
@RequestMapping("/departments")
@RestController
public class DepartmentController {

    private final DepartmentService departmentService;

    public DepartmentController(DepartmentService departmentService) {
        this.departmentService = departmentService;
    }

    @GetMapping
    @Operation(summary = "Get all departments", description = "Retrieve a list of all departments in the system")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Successfully retrieved list of departments")
    })
    public ResponseEntity<List<Department>> getAllDepartments() {
        List<Department> departments = departmentService.getAllDepartments();
        return ResponseEntity.ok(departments);
    }


    @PostMapping
    @Operation(summary = "Create a new department", description = "Add a new department to the system")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Successfully created department"),
            @ApiResponse(responseCode = "400", description = "Invalid department data provided")
    })
    public ResponseEntity<Department> createDepartment(@RequestBody Department department) {
        Department newDepartment = departmentService.addDepartment(department);
        return ResponseEntity.ok(newDepartment);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get a department by ID", description = "Retrieve a department's details by their unique ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Successfully retrieved department details"),
            @ApiResponse(responseCode = "404", description = "Department not found with the provided ID")
    })
    public ResponseEntity<Department> getDepartmentById(@PathVariable UUID id) {
        Department department = departmentService.getDepartmentById(id);
        if (department != null) {
            return ResponseEntity.ok(department);
        }
        return ResponseEntity.notFound().build();
    }


    @PutMapping("/{id}")
    @Operation(summary = "Update an existing department", description = "Modify the details of an existing department")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Successfully updated department"),
            @ApiResponse(responseCode = "404", description = "Department not found with the provided ID"),
            @ApiResponse(responseCode = "400", description = "Invalid department data provided")
    })
    public ResponseEntity<Department> updateDepartment(@PathVariable UUID id, @RequestBody Department department) {
        Department updatedDepartment = departmentService.updateDepartment(id, department);
        return ResponseEntity.ok(updatedDepartment);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a department", description = "Remove a department from the system by their unique ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Successfully deleted department"),
            @ApiResponse(responseCode = "404", description = "Department not found with the provided ID")
    })
    public ResponseEntity<Void> deleteDepartment(@PathVariable UUID id) {
        departmentService.deleteDepartment(id);
        return ResponseEntity.noContent().build();
    }
}

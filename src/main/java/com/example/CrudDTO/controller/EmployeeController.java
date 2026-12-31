
package com.example.CrudDTO.controller;

import com.example.CrudDTO.entity.Employee;
import com.example.CrudDTO.service.EmployeeService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    // 1. Create Employee
    @PostMapping
    public ResponseEntity<Employee> createEmployee(
            @RequestBody Employee employee) {

        Employee employeeCreated =
                employeeService.employeeCreated(employee);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(employeeCreated);
    }

    // 2. Get All Employees
    @GetMapping
    public ResponseEntity<List<Employee>> getAllEmployees() {

        List<Employee> employeeList =
                employeeService.employeeList();

        return ResponseEntity.ok(employeeList);
    }

    // 3. Get Employee By ID
    @GetMapping("/{id}")
    public ResponseEntity<Employee> getEmployee(
            @PathVariable Long id) {

        Employee employeeResponse =
                employeeService.getEmployee(id);

        if (employeeResponse == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(employeeResponse);
    }

    // 4. Update Employee
    @PutMapping("/{id}")
    public ResponseEntity<Employee> updateEmployee(
            @PathVariable Long id,
            @RequestBody Employee employeeRequest) {

        Employee employeeResponse =
                employeeService.updateEmployee(id, employeeRequest);

        if (employeeResponse == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(employeeResponse);
    }

    // 5. Delete Employee Permanently
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEmployee(
            @PathVariable Long id) {

        Boolean isDeleted =
                employeeService.deleteEmployee(id);

        if (!Boolean.TRUE.equals(isDeleted)) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.noContent().build();
    }

    // 6. Soft Delete Employee
    @PatchMapping("/{id}/delete-soft")
    public ResponseEntity<String> deleteEmployeeSoftly(
            @PathVariable Long id) {

        Boolean isDeleted =
                employeeService.deleteEmployeeSoftly(id);

        if (!Boolean.TRUE.equals(isDeleted)) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok("Employee deleted softly");
    }
}

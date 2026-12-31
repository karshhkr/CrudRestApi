package com.example.CrudDTO.service;

import com.example.CrudDTO.entity.Employee;
import com.example.CrudDTO.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeService {
    private final EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }


    //create
    public Employee employeeCreated(Employee employeeRequest) {
        employeeRequest.setDeleted(false);
        Employee employeeResponse =
                employeeRepository.save(employeeRequest);
        return employeeResponse;
    }

    //getAll
    public List<Employee> employeeList() {
        List<Employee> employeeList = employeeRepository. findByDeletedFalse();
        return employeeList;
    }

    //get
    public Employee getEmployee(long id) {
        Optional<Employee> employeeResponse = employeeRepository.findByIdAndDeletedIsFalse(id);
        if (employeeResponse.isPresent()) {
            return employeeResponse.get();
        }
        return null;
    }


    //update
    public Employee updateEmployee(long id, Employee employeeRequest) {
        Optional<Employee> existingEmployee = employeeRepository.findById(id);

        if (existingEmployee.isEmpty()) {
            return null;
        }
        Employee employeetoUpdate = existingEmployee.get();
        employeetoUpdate.setName(employeeRequest.getName());
        employeetoUpdate.setEmail(employeeRequest.getEmail());
        employeetoUpdate.setDepartment(employeeRequest.getDepartment());
        employeetoUpdate.setAge(employeeRequest.getAge());
        employeetoUpdate.setDeleted(false);

        return employeeRepository.save(employeetoUpdate);


    }

    //delete
    public boolean deleteEmployee(long id) {
        Boolean isEmployee = employeeRepository.existsById(id);
        if (!isEmployee) {
            return false;
        }

        employeeRepository.deleteById(id);
        return true;
    }

    //Soft Delete
    public Boolean deleteEmployeeSoftly(long id) {
        Optional<Employee> employeeExisting =
                employeeRepository.findByIdAndDeletedIsFalse(id);
        if (employeeExisting.isEmpty()) {
            return false;

        }
          Employee employeeToSave= employeeExisting.get();
        employeeToSave.setDeleted(true);

       return true;

    }
}

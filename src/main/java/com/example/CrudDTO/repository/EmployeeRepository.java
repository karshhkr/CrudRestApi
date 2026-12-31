package com.example.CrudDTO.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.CrudDTO.entity.Employee;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Component
@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {

Optional<Employee> findByIdAndDeletedIsFalse(Long id);



    List<Employee> findByDeletedFalse();
}
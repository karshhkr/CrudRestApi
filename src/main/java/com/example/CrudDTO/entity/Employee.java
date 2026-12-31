package com.example.CrudDTO.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Name is required")
    @Size(min = 3, max = 50,
            message = "Name must be between 3 and 50 characters")
    @Column(nullable = false, unique = true)
    private String name;

    @NotNull(message = "Age is required")
    @Min(value = 18, message = "Minimum age must be 18")
    @Max(value = 60, message = "Maximum age must be 60")
    @Column(nullable = false)
    private Integer age;

    @NotBlank(message = "Email is required")
    @Email(message = "Enter a valid email")
    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false, updatable = false)
    private int rollNo;

    @NotBlank(message = "Department is required")
    @Size(min = 2, max = 40,
            message = "Department must be between 2 and 40 characters")
    @Column(nullable = false)
    private String department;

    @NotBlank(message = "Position is required")
    @Column(nullable = false)
    private String position;

    @NotNull(message = "Salary is required")
    @Positive(message = "Salary must be positive")
    @Column(nullable = false)
    private Double salary;

    private Boolean deleted = false;
}
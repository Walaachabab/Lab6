package com.udemycourse.springboot.lab_6.Model;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;

@Data
@AllArgsConstructor
public class Employee {

    @Min(value = 100, message = "ID must be more than 2 digits")
    private int id;

    @NotEmpty(message = "Name cannot be empty")
    @Size(min = 4, message = "Name must be more than 4 characters")
    @Pattern(regexp = "^[a-zA-Z ]+$", message = "Name must contain only letters")
    private String name;

    @NotEmpty(message = "Email cannot be empty")
    @Email(message = "Email must be valid")
    private String email;


    @NotEmpty(message = "Phone number cannot be empty")
    @Pattern(regexp = "^05\\d{8}$", message = "Phone number must start with 05 and be exactly 10 digits")
    private String phoneNumber;

    @Min(value = 26, message = "Age must be more than 25")
    private int age;

    @NotEmpty(message = "Position cannot be empty")
    @Pattern(regexp = "supervisor|coordinator" , message = "Position must be supervisor or coordinator")
    private String position;

    @AssertFalse
    private boolean onLeave;

    @PastOrPresent(message = "Hire date must be in the past or present")
    private LocalDate hireDate;

    @Min(value = 0 , message = "Annual leave cannot be negative")
    private int annualLeave;



}

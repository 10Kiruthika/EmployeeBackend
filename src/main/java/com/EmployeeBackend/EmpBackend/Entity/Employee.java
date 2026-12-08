package com.EmployeeBackend.EmpBackend.Entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Entity
@Getter
@Setter
@Table(name="emp_table")
public class Employee {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long id;
    @NotBlank(message="Name is required")
    private String name;

    @NotBlank(message = "Email is required")
    @Email(message="Enter a valid email")
    private String email;
    private Long phoneNo;
    @ManyToOne
    @JoinColumn(name="department_id")
    private Department department;

    @NotNull(message="Salary is required")
    @Positive(message="Salary should be greater than zero")
    @Min(value=15000, message="Salary should be minimum 15000")
    private Long salary;
    private Date joinDate;
}

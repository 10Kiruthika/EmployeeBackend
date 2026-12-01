package com.EmployeeBackend.EmpBackend.Entity;

import jakarta.persistence.*;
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
    Long id;
    String name;
    String email;
    Long phoneNo;
    String department;
    Long salary;
    Date joinDate;
}

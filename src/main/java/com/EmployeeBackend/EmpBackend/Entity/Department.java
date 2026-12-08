package com.EmployeeBackend.EmpBackend.Entity;

import com.EmployeeBackend.EmpBackend.Enum.DepartmentStatus;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDate;
import java.util.List;

@Entity
@Getter
@Setter
@EntityListeners(AuditingEntityListener.class)
public class Department {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long departmentId;
    private String departmentName;
    @Column(unique = true)
    private Long departmentCode;
    private String description;

    @Enumerated(EnumType.STRING)
    private DepartmentStatus status;

    @CreatedDate
    private LocalDate createdDate;

    @OneToMany(mappedBy = "department")
    @JsonIgnore
    private List<Employee> employees;
}

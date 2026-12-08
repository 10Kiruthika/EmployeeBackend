package com.EmployeeBackend.EmpBackend.Dto;

import com.EmployeeBackend.EmpBackend.Enum.DepartmentStatus;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class DepartmentResponseDTO {
    private Long departmentId;
    private String departmentName;
    private Long departmentCode;
    private String description;
    private DepartmentStatus status;
    private LocalDate createdDate;
}

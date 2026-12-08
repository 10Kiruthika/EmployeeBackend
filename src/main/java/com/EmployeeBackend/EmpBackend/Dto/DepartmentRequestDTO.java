package com.EmployeeBackend.EmpBackend.Dto;

import com.EmployeeBackend.EmpBackend.Enum.DepartmentStatus;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DepartmentRequestDTO {
    @NotBlank(message = "Department name is required")
    private String departmentName;
    @NotBlank(message = "Department code is required")
    private Long departmentCode;

    private String description;

    @NotBlank(message = "Department status is required")
    private DepartmentStatus status;

}

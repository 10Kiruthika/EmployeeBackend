package com.EmployeeBackend.EmpBackend.Exception;

public class DepartmentNotFound extends RuntimeException{
    public DepartmentNotFound(){
        super("Department not found");
    }
}

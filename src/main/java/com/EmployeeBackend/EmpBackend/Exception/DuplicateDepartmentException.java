package com.EmployeeBackend.EmpBackend.Exception;

public class DuplicateDepartmentException extends RuntimeException{

    public DuplicateDepartmentException(){
        super("Department code already exist");
    }
}

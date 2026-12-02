package com.EmployeeBackend.EmpBackend;

import org.springframework.context.MessageSourceResolvable;

public class EmployeeNotFound extends RuntimeException{

    public EmployeeNotFound(String message){
        super(message);
    }


}

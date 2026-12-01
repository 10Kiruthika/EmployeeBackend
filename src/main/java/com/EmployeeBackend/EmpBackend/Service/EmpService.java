package com.EmployeeBackend.EmpBackend.Service;

import com.EmployeeBackend.EmpBackend.Entity.Employee;
import com.EmployeeBackend.EmpBackend.Repository.EmpRepository;
import org.springframework.stereotype.Service;

@Service
public class EmpService {

    EmpRepository repo;
    EmpService(EmpRepository repo){
        this.repo=repo;
    }

    public Employee addEmployee(Employee employee) {
        repo.save(employee);
        return employee;

    }
}

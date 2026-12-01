package com.EmployeeBackend.EmpBackend.Controller;

import com.EmployeeBackend.EmpBackend.Entity.Employee;
import com.EmployeeBackend.EmpBackend.Service.EmpService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/employees")
public class EmpController {
    @Autowired
    EmpService service;

    @PostMapping()
    public Employee addEmployee(@RequestBody Employee employee){
        System.out.print("hloo");
        return service.addEmployee(employee);
    }
}

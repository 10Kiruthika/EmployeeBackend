package com.EmployeeBackend.EmpBackend.Controller;

import com.EmployeeBackend.EmpBackend.Dto.DepartmentRequestDTO;
import com.EmployeeBackend.EmpBackend.Dto.DepartmentResponseDTO;
import com.EmployeeBackend.EmpBackend.Entity.Department;
import com.EmployeeBackend.EmpBackend.Service.DepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/departments")
public class DepartmentController {
    @Autowired
    DepartmentService service;

    @GetMapping
    public List<DepartmentResponseDTO> getAllDepartments(){
        return service.getAllDepartments();
    }

    @GetMapping("/{id}")
    public DepartmentResponseDTO getDepartmentById(@PathVariable long id){
        return service.getDepartmentById(id);
    }

    @PostMapping
    public Department addDepartment(@RequestBody DepartmentRequestDTO depart){
        return service.addDepartment(depart);
    }

    @PutMapping("/{id}")
    public String updateDepartment(@PathVariable Long id, @RequestBody DepartmentRequestDTO depart){
        return service.updateDepartment(id, depart);
    }

    @DeleteMapping("/{id}")
    public String deleteDepartment(@PathVariable Long id){
        return service.deleteDepartment(id);
    }


}

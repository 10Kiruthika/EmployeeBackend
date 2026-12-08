package com.EmployeeBackend.EmpBackend.Controller;

import com.EmployeeBackend.EmpBackend.Entity.Employee;
import com.EmployeeBackend.EmpBackend.Service.EmpService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
public class EmpController {
    @Autowired
    EmpService service;

    @GetMapping()
    public Page<Employee> getAllEmployees(@RequestParam int page, @RequestParam int size){
        return service.getAllEmployees(page,size);
    }

    @GetMapping("/{id}")
    public Employee getEmployee(@PathVariable Long id){
        return service.getEmployee(id);
    }

    @GetMapping("/sort")
    public List<Employee> getSortedEmployees(@RequestParam String sortBy, String direction){
        return service.getSortedEmployees(sortBy, direction);
    }

    @GetMapping("/search")
    public List<Employee> getSearchEmployee(@RequestParam String search){

        return service.getSearchEmployee(search);
    }

    @GetMapping("/filter")
    public List<Employee> getFilterEmployees(@RequestParam String department){
        return service.getFilterEmployees(department);
    }

    @PostMapping
    public String addEmployee(@Valid @RequestBody Employee employee, @RequestParam Long departmentCode){
        return service.addEmployee(employee, departmentCode);
    }

    @PutMapping("/{id}")
    public String updateEmployee( @PathVariable Long id,
                                  @Valid @RequestBody Employee employee){
        return service.updateEmployee(id, employee);
    }

    @DeleteMapping("/{id}")
    public String deleteEmployee(@PathVariable Long id){
        return service.deleteEmployee(id);
    }


}

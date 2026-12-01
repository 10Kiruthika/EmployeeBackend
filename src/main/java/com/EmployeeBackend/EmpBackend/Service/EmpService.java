package com.EmployeeBackend.EmpBackend.Service;

import com.EmployeeBackend.EmpBackend.Entity.Employee;
import com.EmployeeBackend.EmpBackend.Repository.EmpRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmpService {

    EmpRepository repo;
    EmpService(EmpRepository repo){
        this.repo=repo;
    }

    public String addEmployee(Employee employee) {
        repo.save(employee);
        return "Employee created Successfully";

    }

    public List<Employee> getAllEmployees() {
        return repo.findAll();
    }

    public Employee getEmployee(Long id) {
        return repo.findById(id).orElseThrow(()->new RuntimeException("Employee not found"));
    }

    public String updateEmployee(Long id,Employee employee) {
        try{
            Employee emp=repo.findById(id).orElseThrow(()->new RuntimeException("Employee not found"));
            emp.setName(employee.getName());
            emp.setEmail(employee.getEmail());
            emp.setDepartment(employee.getDepartment());
            emp.setPhoneNo(employee.getPhoneNo());
            emp.setSalary(employee.getSalary());
            emp.setJoinDate(employee.getJoinDate());
            repo.save(emp);
            return "Employee updated successfully";
        }
        catch(Exception e){
            return "Employee not found";
        }
    }

    public String deleteEmployee(Long id) {
        try{
            repo.findById(id).orElseThrow(()->new RuntimeException());
            repo.deleteById(id);
            return "Employee deleted successfully";
        }
        catch(Exception e){
            return "Employee not found";
        }
    }
}

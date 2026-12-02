package com.EmployeeBackend.EmpBackend.Service;

import com.EmployeeBackend.EmpBackend.EmployeeNotFound;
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

        if(repo.existsByEmail(employee.getEmail())){
            throw new RuntimeException("Employee email already exists");
        }
        else{
            repo.save(employee);
            return "Employee created Successfully";
        }


    }

    public List<Employee> getAllEmployees() {
        return repo.findAll();
    }

    public Employee getEmployee(Long id) {
        return repo.findById(id).orElseThrow(()->new EmployeeNotFound("Employee not found"));
    }

    public String updateEmployee(Long id,Employee employee) {
        try{
            Employee emp=repo.findById(id).orElseThrow(()->new EmployeeNotFound("Employee not found"));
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
            throw new EmployeeNotFound("Employee not found");
        }
    }

    public String deleteEmployee(Long id) {

            repo.findById(id).orElseThrow(()->new EmployeeNotFound("Employee not found"));
            repo.deleteById(id);
            return "Employee deleted successfully";

    }
}

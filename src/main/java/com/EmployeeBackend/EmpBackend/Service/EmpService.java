package com.EmployeeBackend.EmpBackend.Service;

import com.EmployeeBackend.EmpBackend.Exception.DuplicateEmailException;
import com.EmployeeBackend.EmpBackend.Exception.EmployeeNotFound;
import com.EmployeeBackend.EmpBackend.Entity.Employee;
import com.EmployeeBackend.EmpBackend.Repository.EmpRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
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
            throw new DuplicateEmailException("Employee email already exists");
        }
        else{
            repo.save(employee);
            return "Employee created Successfully";
        }


    }

    public Page<Employee> getAllEmployees(int page, int size) {
        return repo.findAll(PageRequest.of(page,size));
    }

    public List<Employee> getSortedEmployees(String sortBy, String direction) {
        Sort sort=direction.equalsIgnoreCase("desc") ?
                Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();

        return repo.findAll(sort);
    }

    public Employee getEmployee(Long id) {
        return repo.findById(id).orElseThrow(()->new EmployeeNotFound("Employee not found"));
    }

    public Employee getSearchEmployee(String search) {
        return repo.findByNameContainingIgnoreCaseOrEmailContainingIgnoreCase(search,search);
    }

    public List<Employee> getFilterEmployees(String department) {
        return repo.findByDepartment(department);
    }

    public String updateEmployee(Long id,Employee employee) {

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

    public String deleteEmployee(Long id) {

            repo.findById(id).orElseThrow(()->new EmployeeNotFound("Employee not found"));
            repo.deleteById(id);
            return "Employee deleted successfully";

    }



}

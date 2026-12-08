package com.EmployeeBackend.EmpBackend.Service;

import com.EmployeeBackend.EmpBackend.Entity.Department;
import com.EmployeeBackend.EmpBackend.Exception.DepartmentNotFound;
import com.EmployeeBackend.EmpBackend.Exception.DuplicateEmailException;
import com.EmployeeBackend.EmpBackend.Exception.EmployeeNotFound;
import com.EmployeeBackend.EmpBackend.Entity.Employee;
import com.EmployeeBackend.EmpBackend.Repository.DepartmentRepository;
import com.EmployeeBackend.EmpBackend.Repository.EmpRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmpService {

    private final EmpRepository repo;
    private final DepartmentRepository departRepo;
    EmpService(EmpRepository repo, DepartmentRepository departRepo){

        this.repo=repo;
        this.departRepo=departRepo;
    }

    public String addEmployee(Employee employee, Long departmentCode) {

        if(repo.existsByEmail(employee.getEmail())){
            throw new DuplicateEmailException("Employee email already exists");
        }

        Department department=departRepo.findByDepartmentCode(departmentCode);
        if(department==null){
            throw new DepartmentNotFound();
        }
        employee.setDepartment(department);
        repo.save(employee);
        return "Employee created Successfully";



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

    public List<Employee> getSearchEmployee(String search) {
        return repo.findByNameContainingIgnoreCaseOrEmailContainingIgnoreCase(search,search);
    }

    public List<Employee> getFilterEmployees(String departmentName) {
        return repo.findByDepartment_DepartmentNameIgnoreCase(departmentName);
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

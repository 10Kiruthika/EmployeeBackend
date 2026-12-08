package com.EmployeeBackend.EmpBackend.Repository;

import com.EmployeeBackend.EmpBackend.Entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmpRepository extends JpaRepository<Employee, Long> {

    public boolean existsByEmail(String email);

    public List<Employee> findByNameContainingIgnoreCaseOrEmailContainingIgnoreCase(String name, String email);

    public List<Employee> findByDepartment_DepartmentNameIgnoreCase(String departmentName);
}

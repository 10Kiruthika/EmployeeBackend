package com.EmployeeBackend.EmpBackend.Repository;

import com.EmployeeBackend.EmpBackend.Entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmpRepository extends JpaRepository<Employee, Long> {

    public boolean existsByEmail(String email);
}

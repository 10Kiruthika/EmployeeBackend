package com.EmployeeBackend.EmpBackend.Service;

import com.EmployeeBackend.EmpBackend.Dto.DepartmentRequestDTO;
import com.EmployeeBackend.EmpBackend.Dto.DepartmentResponseDTO;
import com.EmployeeBackend.EmpBackend.Entity.Department;
import com.EmployeeBackend.EmpBackend.Exception.DepartmentNotFound;
import com.EmployeeBackend.EmpBackend.Exception.DuplicateDepartmentException;
import com.EmployeeBackend.EmpBackend.Repository.DepartmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class DepartmentService {
    @Autowired
    DepartmentRepository repo;

    public Department convertDtoToDepartment(DepartmentRequestDTO reqDto){
        Department department=new Department();

        department.setDepartmentName(reqDto.getDepartmentName());
        department.setDepartmentCode(reqDto.getDepartmentCode());
        department.setDescription(reqDto.getDescription());
        department.setStatus(reqDto.getStatus());
        return department;
    }

    public DepartmentResponseDTO convertDepartmentToDto(Department department){

        DepartmentResponseDTO departmentResponseDTO=new DepartmentResponseDTO();

        departmentResponseDTO.setDepartmentId(department.getDepartmentId());
        departmentResponseDTO.setDepartmentName(department.getDepartmentName());
        departmentResponseDTO.setDepartmentCode(department.getDepartmentCode());
        departmentResponseDTO.setDescription(department.getDescription());
        departmentResponseDTO.setStatus(department.getStatus());
        departmentResponseDTO.setCreatedDate(department.getCreatedDate());

        return departmentResponseDTO;

    }

    public Department addDepartment(DepartmentRequestDTO depart) {
        Department department=convertDtoToDepartment(depart);

        Department check=repo.findByDepartmentCode(department.getDepartmentCode());
        if(check!=null){
            throw new DuplicateDepartmentException();
        }

        return repo.save(department);
    }

    public List<DepartmentResponseDTO> getAllDepartments() {
        List<Department> depart=repo.findAll();
        List<DepartmentResponseDTO> res=new ArrayList<>();

        for(Department d:depart){
            res.add(convertDepartmentToDto(d));
        }
        return res;
    }

    public DepartmentResponseDTO getDepartmentById(long id) {
        Department depart=repo.findById(id).orElseThrow(()->new DepartmentNotFound());
        return convertDepartmentToDto(depart);
    }

    public String updateDepartment(Long id, DepartmentRequestDTO depart) {
        Department department=repo.findById(id).orElseThrow(()->new DepartmentNotFound());
        department.setDepartmentName(depart.getDepartmentName());
        department.setDepartmentCode(depart.getDepartmentCode());
        department.setDescription(depart.getDescription());
        department.setStatus(depart.getStatus());

        repo.save(department);
        return "Department updated successfully";
    }

    public String deleteDepartment(Long id) {
        repo.findById(id).orElseThrow(()->new DepartmentNotFound());
        repo.deleteById(id);
        return "Department Deleted Successfully";
    }
}

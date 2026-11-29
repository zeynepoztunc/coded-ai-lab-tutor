package com.example.coded.service;
import com.example.coded.model.Department;
import com.example.coded.exception.NotFoundException;
import com.example.coded.repository.DepartmentRepository;
import com.example.coded.repository.DepartmentRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class DepartmentService {
    private final DepartmentRepository departmentRepository;

    @Autowired
    public DepartmentService(DepartmentRepository departmentRepository) {
        this.departmentRepository = departmentRepository;
    }
    public Department addDepartment(Department department){
        return departmentRepository.save(department);
    }
    public List<Department> listAllUniversities(){
        System.out.println("came to department service");
        return departmentRepository.findAll();
    }

    public Department updateDepartment(Department department){
        // Make sure the  object has a valid ID
        if (department.getId() == null) {
            throw new IllegalArgumentException("Updated department must have a valid ID.");
        }
        // Check if  exists in the database
        if (departmentRepository.existsById((long) department.getId().intValue())) {
            return departmentRepository.save(department);
        } else {
            throw new NotFoundException("Department with ID " + department.getId() + " is not found.");
        }

    }
    public void deleteDepartment(int id){
        Department department= departmentRepository.findById((long) id)
                .orElseThrow(() -> new NotFoundException("Department with given id is not found"));

        departmentRepository.delete(department);
    }
    public Department findDepartmentById(int id){
        return (Department) departmentRepository.findById((long) id).orElseThrow(() -> new NotFoundException("Department with given id is not found"));
    }


}
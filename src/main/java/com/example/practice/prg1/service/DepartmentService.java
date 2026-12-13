package com.example.practice.prg1.service;

import com.example.practice.prg1.dto.CreateDepartmentRequest;
import com.example.practice.prg1.dto.DepartmentResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface DepartmentService {
    DepartmentResponse createDepartment(CreateDepartmentRequest request);
    Page<DepartmentResponse> getAllDepartments(Pageable pageable);
    DepartmentResponse getDepartmentById(Long id);
    void deleteDepartment(Long id);
}

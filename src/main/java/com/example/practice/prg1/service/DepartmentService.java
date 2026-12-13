package com.example.practice.prg1.service;

import com.example.practice.prg1.dto.CreateDepartmentRequest;
import com.example.practice.prg1.dto.DepartmentResponse;
import java.util.List;

public interface DepartmentService {
    DepartmentResponse createDepartment(CreateDepartmentRequest request);
    List<DepartmentResponse> getAllDepartments();
    DepartmentResponse getDepartmentById(Long id);
}

package com.example.practice.prg1.service;

import com.example.practice.prg1.dto.CreateDepartmentRequest;
import com.example.practice.prg1.dto.DepartmentResponse;
import com.example.practice.prg1.entity.Department;
import com.example.practice.prg1.exception.DepartmentNotFoundException;
import com.example.practice.prg1.repository.DepartmentRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class DepartmentServiceImpl implements DepartmentService {

    private final DepartmentRepository departmentRepository;

    public DepartmentServiceImpl(DepartmentRepository departmentRepository) {
        this.departmentRepository = departmentRepository;
    }

    @Override
    @Transactional
    public DepartmentResponse createDepartment(CreateDepartmentRequest request) {
        Department saved = departmentRepository.save(new Department(request.name(), request.code()));
        return new DepartmentResponse(saved.getId(), saved.getName(), saved.getCode());
    }

    @Override
    @Transactional(readOnly = true)
    public Page<DepartmentResponse> getAllDepartments(Pageable pageable) {
        return departmentRepository.findAll(pageable)
                .map(d -> new DepartmentResponse(d.getId(), d.getName(), d.getCode()));
    }

    @Override
    @Transactional(readOnly = true)
    public DepartmentResponse getDepartmentById(Long id) {
        Department dept = departmentRepository.findById(id)
                .orElseThrow(() -> new DepartmentNotFoundException(id));
        return new DepartmentResponse(dept.getId(), dept.getName(), dept.getCode());
    }

    @Override
    @Transactional
    public void deleteDepartment(Long id) {
        if (!departmentRepository.existsById(id)) {
            throw new DepartmentNotFoundException(id);
        }
        departmentRepository.deleteById(id);
    }
}

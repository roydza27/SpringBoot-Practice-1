package com.example.practice.prg1.dto;

import jakarta.validation.constraints.NotBlank;

public record CreateDepartmentRequest(
        @NotBlank(message = "Department name is required") String name,
        @NotBlank(message = "Department code is required") String code
) {
}

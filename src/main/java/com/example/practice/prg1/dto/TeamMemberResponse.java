package com.example.practice.prg1.dto;

public record TeamMemberResponse(
        Long id,
        String fullName,
        String email,
        String role,
        Long departmentId,
        String departmentCode
) {
}

package com.example.practice.prg1.service;

import com.example.practice.prg1.dto.CreateTeamMemberRequest;
import com.example.practice.prg1.dto.TeamMemberResponse;
import com.example.practice.prg1.entity.Department;
import com.example.practice.prg1.entity.TeamMember;
import com.example.practice.prg1.exception.DepartmentNotFoundException;
import com.example.practice.prg1.repository.DepartmentRepository;
import com.example.practice.prg1.repository.TeamMemberRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class TeamMemberServiceImpl implements TeamMemberService {

    private final TeamMemberRepository teamMemberRepository;
    private final DepartmentRepository departmentRepository;

    public TeamMemberServiceImpl(
            TeamMemberRepository teamMemberRepository,
            DepartmentRepository departmentRepository
    ) {
        this.teamMemberRepository = teamMemberRepository;
        this.departmentRepository = departmentRepository;
    }

    @Override
    @Transactional
    public TeamMemberResponse addMemberToDepartment(Long departmentId, CreateTeamMemberRequest request) {
        Department dept = departmentRepository.findById(departmentId)
                .orElseThrow(() -> new DepartmentNotFoundException(departmentId));

        TeamMember saved = teamMemberRepository.save(
                new TeamMember(request.fullName(), request.email(), request.role(), dept)
        );

        return toResponse(saved, dept);
    }

    @Override
    @Transactional(readOnly = true)
    public List<TeamMemberResponse> getMembersByDepartment(Long departmentId) {
        Department dept = departmentRepository.findById(departmentId)
                .orElseThrow(() -> new DepartmentNotFoundException(departmentId));

        return teamMemberRepository.findByDepartmentId(departmentId).stream()
                .map(m -> toResponse(m, dept))
                .toList();
    }

    private TeamMemberResponse toResponse(TeamMember member, Department dept) {
        return new TeamMemberResponse(
                member.getId(),
                member.getFullName(),
                member.getEmail(),
                member.getRole(),
                dept.getId(),
                dept.getCode()
        );
    }
}

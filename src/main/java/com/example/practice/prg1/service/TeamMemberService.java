package com.example.practice.prg1.service;

import com.example.practice.prg1.dto.CreateTeamMemberRequest;
import com.example.practice.prg1.dto.TeamMemberResponse;
import java.util.List;

public interface TeamMemberService {
    TeamMemberResponse addMemberToDepartment(Long departmentId, CreateTeamMemberRequest request);
    List<TeamMemberResponse> getMembersByDepartment(Long departmentId);
}

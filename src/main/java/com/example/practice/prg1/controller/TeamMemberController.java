package com.example.practice.prg1.controller;

import com.example.practice.prg1.dto.CreateTeamMemberRequest;
import com.example.practice.prg1.dto.TeamMemberResponse;
import com.example.practice.prg1.service.TeamMemberService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
@RequestMapping("/api/departments/{deptId}/members")
public class TeamMemberController {

    private final TeamMemberService teamMemberService;

    public TeamMemberController(TeamMemberService teamMemberService) {
        this.teamMemberService = teamMemberService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public TeamMemberResponse addMember(
            @PathVariable Long deptId,
            @Valid @RequestBody CreateTeamMemberRequest request
    ) {
        return teamMemberService.addMemberToDepartment(deptId, request);
    }

    @GetMapping
    public List<TeamMemberResponse> listMembers(@PathVariable Long deptId) {
        return teamMemberService.getMembersByDepartment(deptId);
    }
}

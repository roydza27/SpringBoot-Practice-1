package com.example.practice.prg1.repository;

import com.example.practice.prg1.entity.TeamMember;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TeamMemberRepository extends JpaRepository<TeamMember, Long> {
    List<TeamMember> findByDepartmentId(Long departmentId);
}

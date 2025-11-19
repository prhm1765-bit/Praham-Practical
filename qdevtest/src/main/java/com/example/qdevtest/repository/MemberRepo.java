package com.example.qdevtest.repository;

import com.example.qdevtest.model.Member;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface MemberRepo extends JpaRepository<Member,Long> {
    List<Member> findByNameContainingIgnoreCase(String name);
    Optional<Member> findByEmail(String email);
    List<Member> findByEmailContainingIgnoreCase(String email);
}

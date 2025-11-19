package com.example.qdevtest.service;

import com.example.qdevtest.model.Member;
import com.example.qdevtest.repository.MemberRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MemberService {

    private final MemberRepo memberRepository;

    public MemberService(MemberRepo memberRepository) {
        this.memberRepository = memberRepository;
    }

    public Member saveMember(Member member) {
        return memberRepository.save(member);
    }

    public List<Member> searchByName(String name) {
        return memberRepository.findByNameContainingIgnoreCase(name);
    }

    public List<Member> searchByEmail(String email) {
        return memberRepository.findByEmailContainingIgnoreCase(email);
    }
}

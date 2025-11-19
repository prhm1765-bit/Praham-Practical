package com.example.qdevtest.controller;

import com.example.qdevtest.model.Member;
import com.example.qdevtest.service.MemberService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/members")
public class MemberController {

    private final MemberService memberService;

    public MemberController(MemberService memberService) {
        this.memberService = memberService;
    }

    @PostMapping
    public Member saveMember(@RequestBody Member member) {
        return memberService.saveMember(member);
    }

    @GetMapping("/name")
    public List<Member> searchByName(@RequestParam String name) {
        return memberService.searchByName(name);
    }

    @GetMapping("/email")
    public List<Member> searchByEmail(@RequestParam String email) {
        return memberService.searchByEmail(email);
    }
}

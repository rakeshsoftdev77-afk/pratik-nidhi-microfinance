package com.pratiknidhi.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import com.pratiknidhi.dto.LoginRequest;
import com.pratiknidhi.dto.LoginResponse;
import com.pratiknidhi.entity.User;
import com.pratiknidhi.exception.CustomException;
import com.pratiknidhi.repository.UserRepository;
import com.pratiknidhi.security.JwtUtil;
import com.pratiknidhi.repository.MemberRepository;
import lombok.RequiredArgsConstructor;
import com.pratiknidhi.entity.Member;
import java.util.List;

@RestController
@RequestMapping("/api/members")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5173")
public class MemberController {

    private final MemberRepository memberRepository;

    @GetMapping
    public List<Member> getAll() {
        return memberRepository.findAll();
    }

    @PostMapping
    public Member save(@RequestBody Member member) {
        return memberRepository.save(member);
    }

    @PutMapping("/{id}")
    public Member update(@PathVariable Integer id, @RequestBody Member member) {
        member.setId(id);
        return memberRepository.save(member);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id) {
        memberRepository.deleteById(id);
    }
}

package com.mtd.gaming_app.controller;
import com.mtd.gaming_app.entity.Member;
import com.mtd.gaming_app.service.MemberService;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/members")
public class MemberController {
    private final MemberService memberService;
    public MemberController(MemberService memberService) { this.memberService = memberService; }
    @GetMapping
    public List<Member> list() { return memberService.list(); }
    @PostMapping
    public Member create(@RequestBody Member m) { return memberService.create(m); }
    @GetMapping("/{id}")
    public Member get(@PathVariable Long id) { return memberService.get(id); }
}

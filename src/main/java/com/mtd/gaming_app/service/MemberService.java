package com.mtd.gaming_app.service;
import com.mtd.gaming_app.entity.Member;
import com.mtd.gaming_app.exception.NotFoundException;
import com.mtd.gaming_app.repository.MemberRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.util.List;
@Service
public class MemberService {
    private final MemberRepository memberRepository;
    public MemberService(MemberRepository memberRepository) { this.memberRepository = memberRepository; }
    public Member create(Member m) { return memberRepository.save(m); }
    public List<Member> list() { return memberRepository.findAll(); }
    public Member get(Long id) { return memberRepository.findById(id).orElseThrow(() -> new NotFoundException("Member not found")); }
    @Transactional
    public Member adjustBalance(Long memberId, BigDecimal delta) {
        Member m = get(memberId);
        m.setBalance(m.getBalance().add(delta));
        return memberRepository.save(m);
    }
}

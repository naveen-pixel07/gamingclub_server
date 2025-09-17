package com.mtd.gaming_app.service;
import com.mtd.gaming_app.entity.Member;
import com.mtd.gaming_app.entity.Recharge;
import com.mtd.gaming_app.repository.RechargeRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
@Service
public class RechargeService {
    private final RechargeRepository rechargeRepository;
    private final MemberService memberService;
    public RechargeService(RechargeRepository rechargeRepository, MemberService memberService) { this.rechargeRepository = rechargeRepository; this.memberService = memberService; }
    @Transactional
    public Recharge createRecharge(Long memberId, BigDecimal amount) {
        Member m = memberService.get(memberId);
        Recharge r = new Recharge(m, amount);
        Recharge saved = rechargeRepository.save(r);
        memberService.adjustBalance(memberId, amount);
        return saved;
    }
}

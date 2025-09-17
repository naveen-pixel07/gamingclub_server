package com.mtd.gaming_app.controller;
import com.mtd.gaming_app.entity.Recharge;
import com.mtd.gaming_app.service.RechargeService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;
@RestController
@RequestMapping("/api/recharges")
public class RechargeController {
    private final RechargeService rechargeService;
    public RechargeController(RechargeService rechargeService) { this.rechargeService = rechargeService; }
    @PostMapping
    public ResponseEntity<Recharge> recharge(@RequestParam Long memberId, @RequestParam BigDecimal amount) {
        Recharge r = rechargeService.createRecharge(memberId, amount);
        return ResponseEntity.ok(r);
    }
}

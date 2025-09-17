package com.mtd.gaming_app.controller;
import com.mtd.gaming_app.entity.PlayTransaction;
import com.mtd.gaming_app.service.TransactionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/api/transactions")
public class TransactionController {
    private final TransactionService transactionService;
    public TransactionController(TransactionService transactionService) { this.transactionService = transactionService; }
    @PostMapping("/play")
    public ResponseEntity<PlayTransaction> play(@RequestParam Long memberId, @RequestParam Long gameId) {
        PlayTransaction tx = transactionService.playGame(memberId, gameId);
        return ResponseEntity.ok(tx);
    }
}

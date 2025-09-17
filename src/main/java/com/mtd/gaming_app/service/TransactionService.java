package com.mtd.gaming_app.service;
import com.mtd.gaming_app.entity.Game;
import com.mtd.gaming_app.entity.Member;
import com.mtd.gaming_app.entity.PlayTransaction;
import com.mtd.gaming_app.exception.InsufficientBalanceException;
import com.mtd.gaming_app.repository.PlayTransactionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
@Service
public class TransactionService {
    private final PlayTransactionRepository transactionRepository;
    private final MemberService memberService;
    private final GameService gameService;
    public TransactionService(PlayTransactionRepository transactionRepository, MemberService memberService, GameService gameService) {
        this.transactionRepository = transactionRepository;
        this.memberService = memberService;
        this.gameService = gameService;
    }
    @Transactional
    public PlayTransaction playGame(Long memberId, Long gameId) {
        Member m = memberService.get(memberId);
        Game g = gameService.get(gameId);
        BigDecimal cost = g.getPrice();
        if (m.getBalance().compareTo(cost) < 0) {
            throw new InsufficientBalanceException("Insufficient balance to play the game");
        }
        m.setBalance(m.getBalance().subtract(cost));
        memberService.create(m);
        PlayTransaction tx = new PlayTransaction(m, g, cost);
        return transactionRepository.save(tx);
    }
}

package com.mtd.gaming_app.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "transactions")
public class PlayTransaction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "member_id")
    private Member member;

    @ManyToOne(optional = false)
    @JoinColumn(name = "game_id")
    private Game game;

    private BigDecimal amt;

    private LocalDateTime date;

    public PlayTransaction() {}
    public PlayTransaction(Member member, Game game, BigDecimal amt) { this.member = member; this.game = game; this.amt = amt; }
    @PrePersist
    public void prePersist() { if (this.date == null) this.date = LocalDateTime.now(); }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Member getMember() { return member; }
    public void setMember(Member member) { this.member = member; }
    public Game getGame() { return game; }
    public void setGame(Game game) { this.game = game; }
    public BigDecimal getAmt() { return amt; }
    public void setAmt(BigDecimal amt) { this.amt = amt; }
    public LocalDateTime getDate() { return date; }
    public void setDate(LocalDateTime date) { this.date = date; }
}

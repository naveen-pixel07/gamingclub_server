package com.mtd.gaming_app.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "games")
public class Game {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private BigDecimal price;
    @Column(length = 1000)
    private String description;
    private String status;
    private Integer minimumPlayerCount;
    private Integer maximumPlayerCount;
    private Integer playerCountMultiple;

    public Game() {}
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public Integer getMinimumPlayerCount() { return minimumPlayerCount; }
    public void setMinimumPlayerCount(Integer minimumPlayerCount) { this.minimumPlayerCount = minimumPlayerCount; }
    public Integer getMaximumPlayerCount() { return maximumPlayerCount; }
    public void setMaximumPlayerCount(Integer maximumPlayerCount) { this.maximumPlayerCount = maximumPlayerCount; }
    public Integer getPlayerCountMultiple() { return playerCountMultiple; }
    public void setPlayerCountMultiple(Integer playerCountMultiple) { this.playerCountMultiple = playerCountMultiple; }
}

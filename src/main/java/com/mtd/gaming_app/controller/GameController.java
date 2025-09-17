package com.mtd.gaming_app.controller;
import com.mtd.gaming_app.entity.Game;
import com.mtd.gaming_app.service.GameService;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/games")
public class GameController {
    private final GameService gameService;
    public GameController(GameService gameService) { this.gameService = gameService; }
    @GetMapping
    public List<Game> list() { return gameService.list(); }
    @PostMapping
    public Game create(@RequestBody Game g) { return gameService.create(g); }
    @GetMapping("/{id}")
    public Game get(@PathVariable Long id) { return gameService.get(id); }
}

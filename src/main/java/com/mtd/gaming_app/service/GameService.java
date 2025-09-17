package com.mtd.gaming_app.service;
import com.mtd.gaming_app.entity.Game;
import com.mtd.gaming_app.exception.NotFoundException;
import com.mtd.gaming_app.repository.GameRepository;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class GameService {
    private final GameRepository gameRepository;
    public GameService(GameRepository gameRepository) { this.gameRepository = gameRepository; }
    public Game create(Game g) { return gameRepository.save(g); }
    public List<Game> list() { return gameRepository.findAll(); }
    public Game get(Long id) { return gameRepository.findById(id).orElseThrow(() -> new NotFoundException("Game not found")); }
}

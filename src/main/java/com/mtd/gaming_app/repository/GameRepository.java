package com.mtd.gaming_app.repository;
import com.mtd.gaming_app.entity.Game;
import org.springframework.data.jpa.repository.JpaRepository;
public interface GameRepository extends JpaRepository<Game, Long> {}

package com.inatel.game;

import com.inatel.game.dto.GameDTO_Out;
import com.inatel.game.dto.GameDTO_In;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController("game/")
public class GameController {

    @Autowired
    GameRepository gameRepository;

    @GetMapping
    public Optional<Game> getGame(@RequestParam Long id){
        return gameRepository.findById(id);
    }

    @GetMapping("/all")
    public Iterable<Game> getGames(){
        return gameRepository.findAll();
    }

    @PostMapping
    public GameDTO_Out postGame(@RequestBody GameDTO_In game){
        return new GameDTO_Out(gameRepository.save(new Game(game)));
    }

}

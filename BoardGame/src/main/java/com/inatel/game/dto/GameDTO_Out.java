package com.inatel.game.dto;

import com.inatel.game.Game;

public record GameDTO_Out(
        String name,
        int id
){
    public GameDTO_Out(Game game) {
        this(game.getName(), game.getId());
    }
}

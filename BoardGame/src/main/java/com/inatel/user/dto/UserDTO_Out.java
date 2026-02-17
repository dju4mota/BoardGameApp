package com.inatel.user.dto;

import com.inatel.game.Game;
import com.inatel.user.User;

public record UserDTO_Out(
        String name,
        int id
){
    public UserDTO_Out(User user) {
        this(user.getName(), user.getId());
    }
}

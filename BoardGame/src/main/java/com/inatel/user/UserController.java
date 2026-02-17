package com.inatel.user;

import com.inatel.game.Game;
import com.inatel.game.GameRepository;
import com.inatel.game.dto.GameDTO_In;
import com.inatel.game.dto.GameDTO_Out;
import com.inatel.user.dto.UserDTO_In;
import com.inatel.user.dto.UserDTO_Out;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController("user/")
public class UserController {

    @Autowired
    UserRepository userRepository;

    @GetMapping
    public Optional<User> getUser(@RequestParam Long id){
        return userRepository.findById(id);
    }

    @GetMapping("/all")
    public Iterable<User> getUsers(){
        return userRepository.findAll();
    }

    @PostMapping
    public UserDTO_Out postUser(@RequestBody UserDTO_In user){
        return new UserDTO_Out(userRepository.save(new User(user)));
    }
}

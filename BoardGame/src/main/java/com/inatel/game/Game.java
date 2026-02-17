package com.inatel.game;

import com.inatel.enums.Genre;
import com.inatel.game.dto.GameDTO_In;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity
public class Game {

    @Id
    @GeneratedValue
    private int id;
    private String name;
    private int maxPlayers;
    private int minPlayers;
    private int releaseDate;
    private Genre genre;

    public Game() {
    }

    public Game(int id, String name, int maxPlayers, int minPlayers, int releaseDate, Genre genre) {
        this.id = id;
        this.name = name;
        this.maxPlayers = maxPlayers;
        this.minPlayers = minPlayers;
        this.releaseDate = releaseDate;
        this.genre = genre;
    }

    public Game(GameDTO_In gameDTOCreate) {
        this.name = gameDTOCreate.name();
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setMaxPlayers(int maxPlayers) {
        this.maxPlayers = maxPlayers;
    }

    public void setMinPlayers(int minPlayers) {
        this.minPlayers = minPlayers;
    }

    public void setReleaseDate(int releaseDate) {
        this.releaseDate = releaseDate;
    }

    public void setGenre(Genre genre) {
        this.genre = genre;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getMaxPlayers() {
        return maxPlayers;
    }

    public int getMinPlayers() {
        return minPlayers;
    }

    public int getReleaseDate() {
        return releaseDate;
    }

    public Genre getGenre() {
        return genre;
    }

    @Override
    public String toString() {
        return "Game{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", maxPlayers=" + maxPlayers +
                ", minPlayers=" + minPlayers +
                ", releaseDate=" + releaseDate +
                ", genre=" + genre +
                '}';
    }
}

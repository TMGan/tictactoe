package com.example.tictactoe.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
public class Game {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column
    private LocalDateTime date;
    @Column
    private String winner;


    public LocalDateTime getDate() {
        return date;
    }

    public void setDate(LocalDateTime date) {
        this.date = date;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getWinner() {
        return winner;
    }

    public void setWinner(String winner) {
        this.winner = winner;
    }

    public Game() {

    }

    public Game(String winner, LocalDateTime date) {
        this.winner=winner;
        this.date=date;
    }

    @Override
    public String toString() {
        return "Game{" +
                "date=" + date +
                ", id=" + id +
                ", winner='" + winner + '\'' +
                '}';
    }
}

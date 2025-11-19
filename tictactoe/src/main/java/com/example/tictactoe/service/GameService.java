package com.example.tictactoe.service;

import com.example.tictactoe.model.Game;
import com.example.tictactoe.repository.GameRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class GameService {

    @Autowired
    private GameRepository gameRepository;

    public void saveGame(String winner) {
        Game game = new Game(winner, LocalDateTime.now());
        gameRepository.save(game);
    }

    public List<Game> getAllGames() {
        return gameRepository.findAll();
    }

    public String checkWinner(String[][] board) {
        // Checks rows
        for (int i = 0; i < 3; i++) {
            if (board[i][0] != null && board[i][0].equals(board[i][1]) && board[i][0].equals(board[i][2])) {
                return board[i][0];
            }
        }
        //Checks columns
        for (int j = 0; j < 3; j++) {
            if (board[0][j] != null && board[0][j].equals(board[1][j]) && board[0][j].equals(board[2][j])) {
                return board[0][j];
            }
        }
        //Checks diagonals
        if (board[0][0] != null && board[0][0].equals(board[1][1]) && board[0][0].equals(board[2][2])) {
            return board[0][0];
        }
        if (board[0][2] != null && board[0][2].equals(board[1][1]) && board[0][2].equals(board[2][0])) {
        }
        // Checks for draw
        boolean isFull=true;
        for(int i=0;i<3;i++) {
            for(int j=0; j<3; j++) {
                if (board[i][j]==null) {
                    isFull = false;
                    break;
                }
            }
        }
        return isFull ? "Draw" : null;
    }
}

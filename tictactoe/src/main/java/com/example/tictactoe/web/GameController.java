package com.example.tictactoe.web;

import com.example.tictactoe.model.Game;
import com.example.tictactoe.service.GameService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.support.SessionStatus;

import java.util.List;

@Controller
@SessionAttributes({"board", "currentPlayer", "gameStatus"})
public class GameController {

    private final GameService gameService;

    @Autowired
    public GameController(GameService gameService) {
        this.gameService = gameService;
    }

    @GetMapping("/")
    public String showGameBoard(Model model) {
        if (!model.containsAttribute("board")) {
            model.addAttribute("board", new String[3][3]);
            model.addAttribute("currentPlayer", "X");
            model.addAttribute("gameStatus", "");
            System.out.println("Initialized: currentPlayer=X, board=new");
        }
        return "game";
    }

    @PostMapping("/move")
    public String makeMove(@RequestParam int row, @RequestParam int col,
                           @SessionAttribute String currentPlayer,
                           @SessionAttribute String[][] board, Model model) {
        System.out.println("Move: row=" + row + ", col=" + col + ", player=" + currentPlayer);
        if (board[row][col] == null) {
            board[row][col] = currentPlayer;
            String winner = gameService.checkWinner(board);
            if (winner != null) {
                gameService.saveGame(winner);
                model.addAttribute("gameStatus", winner.equals("Draw") ? "It's a Draw!" : winner + " Wins!");
                System.out.println("Game over: " + winner);
                return "game";
            }
            model.addAttribute("currentPlayer", currentPlayer.equals("X") ? "O" : "X");
            model.addAttribute("gameStatus", "");
        }
        return "game";
    }

    @PostMapping("/reset")
    public String resetGame(SessionStatus sessionStatus, Model model) {
        sessionStatus.setComplete();
        model.addAttribute("board", new String[3][3]);
        model.addAttribute("currentPlayer", "X");
        model.addAttribute("gameStatus", "");
        return "redirect:/";
    }

    @GetMapping("/history")
    public String showGameHistory(Model model) {
        List<Game> games = gameService.getAllGames();
        model.addAttribute("games", games);
        return "history";
    }
}

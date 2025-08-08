package tictactoe.controllers;

import tictactoe.models.Game;
import tictactoe.models.GameState;
import tictactoe.models.Player;
import tictactoe.models.WinningStrategyType;

import java.util.List;

public class GameController {

    public Game startGame(int size, List<Player> players, List<WinningStrategyType> winningStrategyTypes) {
        return Game.getBuilder()
                .setSize(size)
                .setPlayers(players)
                .setWinningStrategyTypes(winningStrategyTypes)
                .build();
    }

    public void displayBoard(Game game) {
        game.getBoard().display();
    }

    public void makeMove(Game game) {
        game.makeMove();
    }

    public GameState checkGameStatus(Game game) {
        return game.getGameState();
    }

    public Player getWinner(Game game) {
        return game.getWinner();
    }

    public void undo(Game game, int undoCount) {
        game.undo(undoCount);
    }

    public int getMoveCount(Game game) {
        return game.getHistory().size();
    }
}

// 1. start a new game with given input/configuration
// 2. initialise and display the board
// 3. make move
// 4. sget game status
// 5. get game winner

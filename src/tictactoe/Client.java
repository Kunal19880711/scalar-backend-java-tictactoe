package tictactoe;

// TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

import tictactoe.controllers.GameController;
import tictactoe.models.*;

import java.util.List;

public class Client {
    public static void main(String[] args) {
        GameController gameController = new GameController();

        Player alice = new HumanPlayer("Alice", new Symbol('X'));
        Player bot = new BotPlayer("Bot", new Symbol('O'), BotDifficultyLevel.EASY);
        List<Player> players = List.of(alice, bot);

        List<WinningStrategyType> winningStrategyTypes = List.of(
                WinningStrategyType.ROW,
                WinningStrategyType.COLUMN,
                WinningStrategyType.DIAGONAL,
                WinningStrategyType.CORNER
        );

        Game game = gameController.startGame(3, players, winningStrategyTypes);
        while(gameController.checkGameStatus(game).equals(GameState.IN_PROGRESS)) {
            gameController.displayBoard(game);
            gameController.makeMove(game);
//            game.setGameState(GameState.DRAW);
//            break; // For testing purposes, we break after one move
        }

        if(gameController.checkGameStatus(game).equals(GameState.DRAW)) {
            System.out.println("The game is a draw!");
        } else {
            System.out.println("The winner is: " + gameController.getWinner(game).getName());
        }
    }
}
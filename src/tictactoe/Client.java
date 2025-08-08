package tictactoe;

// TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

import tictactoe.controllers.GameController;
import tictactoe.models.*;

import java.util.List;
import java.util.Scanner;

public class Client {
    private static final Scanner scanner = new Scanner(System.in);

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

            gameController.displayBoard(game);
            System.out.println("How many moves do you want to undo? (Enter a number, or 0 to skip):");
            int undoCount = scanner.nextInt();
            gameController.undo(game, undoCount);
        }

        if(gameController.checkGameStatus(game).equals(GameState.DRAW)) {
            System.out.println("The game is a draw!");
        } else {
            System.out.println("The winner is: " + gameController.getWinner(game).getName());
        }
    }
}
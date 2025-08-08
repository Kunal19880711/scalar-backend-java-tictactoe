package tictactoe.models;

import tictactoe.validations.moveValidations.MoveValidation;

import java.util.Scanner;

public class HumanPlayer extends Player {

    private final Scanner scanner = new Scanner(System.in);

    public HumanPlayer(String name, Symbol symbol) {
        super(name, PlayerType.HUMAN, symbol);
    }

    @Override
    public Move makeMove(Board board) {
        while (true) {
            System.out.println("Player " + getName() + ", it's your turn!");
            System.out.println("Your symbol is: " + getSymbol().getCharacter());
            System.out.printf("Enter the row [0-%d]: ", board.getSize() - 1);
            int row = scanner.nextInt();
            System.out.printf("Enter the column [0-%d]: ", board.getSize() - 1);
            int col = scanner.nextInt();

            Move move = new Move(new Cell(row, col), this);

            // validation
            if (validateMove(move, board)) {
                return move;
            }
        }
    }

    private boolean validateMove(Move move, Board board) {
        try {
            MoveValidation.validate(move, board);
            return true;
        } catch (RuntimeException e) {
            System.out.println("Invalid move: " + e.getMessage());
            return false;
        }
    }
}

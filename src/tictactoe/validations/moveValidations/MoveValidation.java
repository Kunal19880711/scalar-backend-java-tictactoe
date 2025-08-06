package tictactoe.validations.moveValidations;

import tictactoe.exceptions.CellAlreadyOccupiedException;
import tictactoe.exceptions.OutOfBoardException;
import tictactoe.models.Board;
import tictactoe.models.CellState;
import tictactoe.models.Move;

public class MoveValidation {
    public static void validate(Move move, Board board) {
        int row = move.getCell().getRow();
        int column = move.getCell().getColumn();
        int size = board.getSize();
        if (row < 0 || row >= size || column < 0 || column >= size) {
            throw new OutOfBoardException("Invalid move: (" + row + ", " + column + ") is out of bounds for board size " + size);
        }
        CellState cellState = board.getGrid().get(row).get(column).getCellState();
        if (cellState.equals(CellState.FILLED) || cellState.equals(CellState.BLOCKED)) {
            throw new CellAlreadyOccupiedException("Invalid move: Cell (" + row + ", " + column + ") is already occupied.");
        }
    }
}

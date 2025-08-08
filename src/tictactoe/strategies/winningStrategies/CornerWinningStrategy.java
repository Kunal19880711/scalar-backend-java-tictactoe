package tictactoe.strategies.winningStrategies;

import tictactoe.models.Board;
import tictactoe.models.Move;
import tictactoe.models.Symbol;

import java.util.List;

public class CornerWinningStrategy implements WinningStrategy{
    @Override
    public boolean checkWinner(Board board, Move move) {
        int size = board.getSize();
        List<List<Integer>> corners = List.of(
                List.of(0, 0), // Top-left corner
                List.of(0, size - 1), // Top-right corner
                List.of(size - 1, 0), // Bottom-left corner
                List.of(size - 1, size - 1) // Bottom-right corner
        );
        return corners.stream().allMatch((rowCol) -> {
            int row = rowCol.get(0);
            int col = rowCol.get(1);
            return move.getPlayer().getSymbol().equals(getSymbol(row, col, board));
        });
    }

    private Symbol getSymbol(int row, int col, Board board) {
        return board.getGrid().get(row).get(col).getSymbol();
    }

    @Override
    public void handleUndo(Board board, Move move) {

    }
}

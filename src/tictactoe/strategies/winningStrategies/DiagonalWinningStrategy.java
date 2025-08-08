package tictactoe.strategies.winningStrategies;

import tictactoe.models.Board;
import tictactoe.models.Move;
import tictactoe.models.Player;

import java.util.HashMap;
import java.util.Map;

public class DiagonalWinningStrategy implements WinningStrategy{
    private final Map<Player, Integer> diagCountMap;
    private final Map<Player, Integer> antiDiagCountMap;

    public DiagonalWinningStrategy() {
        diagCountMap = new HashMap<>();
        antiDiagCountMap = new HashMap<>();
    }

    @Override
    public boolean checkWinner(Board board, Move move) {
        int size = board.getSize();
        int row = move.getCell().getRow();
        int col = move.getCell().getColumn();

        if(row == col) {
            diagCountMap.putIfAbsent(move.getPlayer(), 0);
            diagCountMap.put(move.getPlayer(), diagCountMap.get(move.getPlayer()) + 1);
            if(diagCountMap.get(move.getPlayer()) == size) {
                return true;
            }
        }
        if(row + col == size - 1) {
            antiDiagCountMap.putIfAbsent(move.getPlayer(), 0);
            antiDiagCountMap.put(move.getPlayer(), antiDiagCountMap.get(move.getPlayer()) + 1);
            return antiDiagCountMap.get(move.getPlayer()) == size;
        }
        return false;
    }

    @Override
    public void handleUndo(Board board, Move move) {
        int size = board.getSize();
        int row = move.getCell().getRow();
        int col = move.getCell().getColumn();

        if(row == col) {
            diagCountMap.put(move.getPlayer(), diagCountMap.get(move.getPlayer()) - 1);
        }
        if(row + col == size - 1) {
            antiDiagCountMap.put(move.getPlayer(), antiDiagCountMap.get(move.getPlayer()) - 1);
        }
    }
}

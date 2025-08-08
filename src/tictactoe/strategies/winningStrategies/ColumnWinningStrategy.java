package tictactoe.strategies.winningStrategies;

import tictactoe.models.Board;
import tictactoe.models.Move;
import tictactoe.models.Player;

import java.util.HashMap;
import java.util.Map;

public class ColumnWinningStrategy implements WinningStrategy {

    private final Map<Integer, Map<Player, Integer>> columnMap;

    public ColumnWinningStrategy() {
        columnMap = new HashMap<>();
    }

    @Override
    public boolean checkWinner(Board board, Move move) {
        int column = move.getCell().getColumn();

        columnMap.putIfAbsent(column, new HashMap<>());
        Map<Player, Integer> countMap = columnMap.get(column);
        countMap.putIfAbsent(move.getPlayer(), 0);
        countMap.put(move.getPlayer(), countMap.get(move.getPlayer()) + 1);

        return countMap.get(move.getPlayer()) == board.getSize();
    }

    @Override
    public void handleUndo(Board board, Move move) {
        int column = move.getCell().getColumn();
        Map<Player, Integer> countMap = columnMap.get(column);
        countMap.put(move.getPlayer(), countMap.get(move.getPlayer()) - 1);
    }
}

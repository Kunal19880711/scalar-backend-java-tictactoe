package tictactoe.strategies.winningStrategies;

import tictactoe.models.Board;
import tictactoe.models.Move;
import tictactoe.models.Player;

import java.util.HashMap;
import java.util.Map;

public class RowWinningStrategy implements WinningStrategy {
    private Map<Integer, Map<Player, Integer>> rowMap;

    public RowWinningStrategy() {
        rowMap = new HashMap<>();
    }

    @Override
    public boolean checkWinner(Board board, Move move) {
        int row = move.getCell().getRow();

        rowMap.putIfAbsent(row, new HashMap<>());
        Map<Player, Integer> countMap = rowMap.get(row);
        countMap.putIfAbsent(move.getPlayer(), 0);
        countMap.put(move.getPlayer(), countMap.get(move.getPlayer()) + 1);

        return countMap.get(move.getPlayer()) == board.getSize();
    }

    @Override
    public void handleUndo(Board board, Move move) {
        int row = move.getCell().getRow();
        Map<Player, Integer> countMap = rowMap.get(row);
        countMap.put(move.getPlayer(), countMap.get(move.getPlayer()) - 1);
    }


}

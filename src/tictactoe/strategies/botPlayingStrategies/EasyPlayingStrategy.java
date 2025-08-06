package tictactoe.strategies.botPlayingStrategies;

import tictactoe.models.*;

import java.util.List;

public class EasyPlayingStrategy implements BotPlayingStrategy {

    @Override
    public Move makeMove(Board board, Player player) {
        // Easy strategy: just find the first empty cell and place the player's symbol there
        for (List<Cell> row : board.getGrid()) {
            for (Cell cell : row) {
                if (cell.getCellState().equals(CellState.EMPTY)) {
                    return new Move(cell, player);
                }
            }
        }
        return null;
    }
}
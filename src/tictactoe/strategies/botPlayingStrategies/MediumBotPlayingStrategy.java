package tictactoe.strategies.botPlayingStrategies;

import tictactoe.models.*;

import java.util.List;

public class MediumBotPlayingStrategy implements BotPlayingStrategy {
    @Override
    public Move makeMove(Board board, Player player) {
        // Medium strategy: find all unoccupied cells and choose one randomly
        List<Cell> unoccupiedCells = board.getGrid().stream()
                .flatMap(List::stream)
                .filter(cell -> cell.getCellState().equals(CellState.EMPTY))
                .toList();

        if (unoccupiedCells.isEmpty()) {
            return null; // No valid moves available
        }

        // Randomly select one of the unoccupied cells
        int randomIndex = (int) (Math.random() * unoccupiedCells.size());
        Cell selectedCell = unoccupiedCells.get(randomIndex);
        return new Move(selectedCell, player);
    }
}
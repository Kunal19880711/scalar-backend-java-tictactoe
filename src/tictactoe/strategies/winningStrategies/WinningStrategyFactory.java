package tictactoe.strategies.winningStrategies;

import tictactoe.models.WinningStrategyType;

public class WinningStrategyFactory {
    public static WinningStrategy getWinningStrategy(WinningStrategyType winningStrategyType) {
        return switch (winningStrategyType) {
            case ROW -> new RowWinningStrategy();
            case COLUMN -> new ColumnWinningStrategy();
            case DIAGONAL -> new DiagonalWinningStrategy();
            case CORNER -> new CornerWinningStrategy();
            default -> throw new IllegalArgumentException("Invalid Winning Strategy Type");
        };
    }
}

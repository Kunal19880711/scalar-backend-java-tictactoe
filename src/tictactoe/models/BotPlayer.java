package tictactoe.models;

import tictactoe.strategies.botPlayingStrategies.BotPlayingFactory;
import tictactoe.strategies.botPlayingStrategies.BotPlayingStrategy;

public class BotPlayer extends Player {
    private BotDifficultyLevel difficultyLevel;

    public BotPlayer(String name, Symbol symbol, BotDifficultyLevel difficultyLevel) {
        super(name, PlayerType.BOT, symbol);
        this.difficultyLevel = difficultyLevel;
    }

    @Override
    public Move makeMove(Board board) {
        System.out.println("Player " + getName() + ", it's your turn!");
        System.out.println("Your symbol is: " + getSymbol().getCharacter());

        BotPlayingStrategy botPlayingStrategy = BotPlayingFactory.getBotPlayingStrategy(difficultyLevel);
        return botPlayingStrategy.makeMove(board, this);
    }

    public BotDifficultyLevel getDifficultyLevel() {
        return difficultyLevel;
    }

    public void setDifficultyLevel(BotDifficultyLevel difficultyLevel) {
        this.difficultyLevel = difficultyLevel;
    }

}

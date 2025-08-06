package tictactoe.strategies.botPlayingStrategies;

import tictactoe.models.BotDifficultyLevel;

public class BotPlayingFactory {
    public static BotPlayingStrategy getBotPlayingStrategy(BotDifficultyLevel difficultyLevel) {
        return switch (difficultyLevel) {
            case EASY -> new EasyPlayingStrategy();
            case MEDIUM -> new MediumBotPlayingStrategy();
            case HARD -> new HardBotPlayingStrategy();
            default -> throw new IllegalArgumentException("Unknown difficulty level: " + difficultyLevel);
        };
    }
}

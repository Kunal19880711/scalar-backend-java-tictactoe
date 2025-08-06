package tictactoe.models;

public class BotPlayer extends Player {
    private BotDifficultyLevel difficultyLevel;

    public BotPlayer(String name, Symbol symbol, BotDifficultyLevel difficultyLevel) {
        super(name, PlayerType.BOT, symbol);
        this.difficultyLevel = difficultyLevel;
    }

    @Override
    public Move makeMove(Board board) {
        System.out.println("Bot " + getName() + " is not playing yet.");
        return null; // Placeholder for bot move logic
    }

    public BotDifficultyLevel getDifficultyLevel() {
        return difficultyLevel;
    }

    public void setDifficultyLevel(BotDifficultyLevel difficultyLevel) {
        this.difficultyLevel = difficultyLevel;
    }

}

package tictactoe.strategies.botPlayingStrategies;

import tictactoe.models.Board;
import tictactoe.models.Move;
import tictactoe.models.Player;

public class HardBotPlayingStrategy implements  BotPlayingStrategy {

    @Override
    public Move makeMove(Board board, Player player) {
        return new MediumBotPlayingStrategy().makeMove(board, player);
    }
}

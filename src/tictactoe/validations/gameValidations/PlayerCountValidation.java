package tictactoe.validations.gameValidations;

import tictactoe.exceptions.MaximumBotCountReached;
import tictactoe.exceptions.MinimumPlayerNotReached;
import tictactoe.models.Player;
import tictactoe.models.PlayerType;

import java.util.List;

public class PlayerCountValidation {
    public static void validate(List<Player> players) {
        if (players == null || players.size() < 2) {
            throw new MinimumPlayerNotReached("At least two players are required to start a game.");
        }

        int numBotPlayers = (int) players.stream()
                .filter(player -> player.getPlayerType().equals(PlayerType.BOT))
                .count();
        if (numBotPlayers > 1) {
            throw new MaximumBotCountReached("Only one bot is allowed for the game.");
        }
    }
}

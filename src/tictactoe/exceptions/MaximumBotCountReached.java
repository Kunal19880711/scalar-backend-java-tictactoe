package tictactoe.exceptions;

public class MaximumBotCountReached extends RuntimeException{
    public MaximumBotCountReached(String message) {
        super(message);
    }
}

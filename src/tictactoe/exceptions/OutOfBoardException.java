package tictactoe.exceptions;

public class OutOfBoardException extends RuntimeException{
    public OutOfBoardException(String message) {
        super(message);
    }
}


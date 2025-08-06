package tictactoe.exceptions;

public class UniqueSymbolException extends RuntimeException{
    public UniqueSymbolException(String message) {
        super(message);
    }
}
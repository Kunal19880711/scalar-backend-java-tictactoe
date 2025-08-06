package tictactoe.models;

import tictactoe.validations.gameValidations.PlayerCountValidation;
import tictactoe.validations.gameValidations.UniqueValidations;

import java.util.List;

public class Game {
    private Board board;
    private List<Player> players;
    private Player winner;
    private GameState gameState;
    private int nextPlayerIndex;
    private List<Move> history;
    private List<WinningStrategyType> winningStrategyTypes;

    public Game(Builder builder) {
        this.board = new Board(builder.size);
        this.players = builder.players;
        this.winningStrategyTypes = builder.winningStrategyTypes;
        this.nextPlayerIndex = 0; // Start with the first player
        this.gameState = GameState.IN_PROGRESS; // Initial game state
        this.history = List.of(); // Initialize with an empty history
    }

    public void makeMove() {
        // 1. fetch player to make the move
        Player currentPlayer = players.get(nextPlayerIndex);
        // 2. change the next player index
        nextPlayerIndex = (nextPlayerIndex + 1) % players.size(); // Change to the next player
        // 3. get the move by calling player.makeMove
        Move move = currentPlayer.makeMove(board);
        // 4. Update the board with the move
        int row = move.getCell().getRow();
        int column = move.getCell().getColumn();
        Cell cell = board.getGrid().get(row).get(column);
        cell.setCellState(CellState.FILLED);
        cell.setSymbol(currentPlayer.getSymbol());
        // 5. Store the move in history
        // 6. check winner and update game status
    }

    public Board getBoard() {
        return board;
    }

    public void setBoard(Board board) {
        this.board = board;
    }

    public List<Player> getPlayers() {
        return players;
    }

    public void setPlayers(List<Player> players) {
        this.players = players;
    }

    public Player getWinner() {
        return winner;
    }

    public void setWinner(Player winner) {
        this.winner = winner;
    }

    public GameState getGameState() {
        return gameState;
    }

    public void setGameState(GameState gameState) {
        this.gameState = gameState;
    }

    public int getNextPlayerIndex() {
        return nextPlayerIndex;
    }

    public void setNextPlayerIndex(int nextPlayerIndex) {
        this.nextPlayerIndex = nextPlayerIndex;
    }

    public List<Move> getHistory() {
        return history;
    }

    public void setHistory(List<Move> history) {
        this.history = history;
    }

    public List<WinningStrategyType> getWinningStrategyTypes() {
        return winningStrategyTypes;
    }

    public void setWinningStrategyTypes(List<WinningStrategyType> winningStrategyTypes) {
        this.winningStrategyTypes = winningStrategyTypes;
    }

    public static Builder getBuilder() {
        return new Builder();
    }

    public static class Builder{
        private int size;
        private List<Player> players;
        private List<WinningStrategyType> winningStrategyTypes;

        public Builder setSize(int size) {
            this.size = size;
            return this;
        }

        public Builder setPlayers(List<Player> players) {
            this.players = players;
            return this;
        }

        public Builder setWinningStrategyTypes(List<WinningStrategyType> winningStrategyTypes) {
            this.winningStrategyTypes = winningStrategyTypes;
            return this;
        }

        public void validate() {
            UniqueValidations.validate(players);
            PlayerCountValidation.validate(players);
        }

        public Game build() {
            validate();
            return new Game(this);
        }
    }
}

package tictactoe.models;

import tictactoe.strategies.winningStrategies.WinningStrategy;
import tictactoe.strategies.winningStrategies.WinningStrategyFactory;
import tictactoe.validations.gameValidations.PlayerCountValidation;
import tictactoe.validations.gameValidations.UniqueValidations;

import java.util.LinkedList;
import java.util.List;

public class Game {
    private Board board;
    private List<Player> players;
    private Player winner;
    private GameState gameState;
    private int nextPlayerIndex;
    private LinkedList<Move> history;
    private List<WinningStrategyType> winningStrategyTypes;
    private final List<WinningStrategy> winningStrategies;

    public Game(Builder builder) {
        this.board = new Board(builder.size);
        this.players = builder.players;
        this.winningStrategyTypes = builder.winningStrategyTypes;
        this.winningStrategies = this.winningStrategyTypes.stream()
                .map(WinningStrategyFactory::getWinningStrategy)
                .toList();
        this.nextPlayerIndex = 0; // Start with the first player
        this.gameState = GameState.IN_PROGRESS; // Initial game state
        this.history = new LinkedList<>(); // Initialize with an empty history
    }

    public boolean checkWinner(Move move) {
        return winningStrategies.stream()
                .anyMatch(strategy -> strategy.checkWinner(board, move));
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
        history.add(move);
        // 6. check winner and update game status
        if (checkWinner(move)) {
            // update winner and game state
            winner = currentPlayer;
            gameState = GameState.SUCCESS;
        }
        // 7. check if the game is a draw
        else if (history.size() == board.getSize() * board.getSize()) {
            winner = null;
            gameState = GameState.DRAW;
        }
    }

    public void undo(int undoCount) {
        if (undoCount < 0) {
            System.out.println("Invalid undo count. Must be greater than or equal to 0.");
            return;
        }
        if (undoCount > history.size()) {
            System.out.println("Cannot undo more moves than have been made. Undoing all moves.");
            undoCount = history.size();
        }
        for (int i = 0; i < undoCount; i++) {
            undo();
        }
    }

    public void undo() {
        // We need to rever all steps done to amke a move

        // roll back the nextPlayerIndex
        nextPlayerIndex = (nextPlayerIndex - 1 + players.size()) % players.size(); // Roll back to the previous player
        // Get move and remove from history
        if (history.isEmpty()) {
            System.out.println("No moves to undo.");
            return;
        }
        Move lastMove = history.removeLast(); // Remove the last move from history
        // revert the move from the board
        int row = lastMove.getCell().getRow();
        int column = lastMove.getCell().getColumn();
        Cell cell = board.getGrid().get(row).get(column);
        cell.setCellState(CellState.EMPTY);
        cell.setSymbol(null);
        // revert the strategy count map
        winningStrategies.forEach(strategy -> strategy.handleUndo(board, lastMove));
        // set the winner to null
        winner = null;
        // set the game state to IN_PROGRESS
        gameState = GameState.IN_PROGRESS;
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

    public void setHistory(LinkedList<Move> history) {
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

    public static class Builder {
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

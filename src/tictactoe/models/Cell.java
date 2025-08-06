package tictactoe.models;

public class Cell {
    private int row;
    private int column;
    private Symbol symbol;
    private CellState cellState;

    public Cell(int row, int column) {
        this.row = row;
        this.column = column;
        symbol = null; // Initially, the cell is empty
        cellState = CellState.EMPTY; // Initially, the cell state is empty
    }

    public void display() {
        if(cellState.equals(CellState.EMPTY)) {
            System.out.print("| - |"); // Display empty cell
        } else {
            System.out.print("| " + symbol.getCharacter() + " |"); // Display the symbol in the cell
        }
    }

    public int getRow() {
        return row;
    }

    public int getColumn() {
        return column;
    }

    public Symbol getSymbol() {
        return symbol;
    }

    public void setSymbol(Symbol symbol) {
        this.symbol = symbol;
    }

    public CellState getCellState() {
        return cellState;
    }

    public void setCellState(CellState cellState) {
        this.cellState = cellState;
    }
}

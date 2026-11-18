package model;

public class SudokuBoard {
    private int[][] grid;
    private int[][] initialGrid; // Para recordar qué números son fijos y no se pueden borrar

    public SudokuBoard(int[][] initialSetup) {
    	
    }

    // Precondició: row i col entre 0 i 8. num entre 1 i 9.
    public boolean placeNumber(int row, int col, int num) {
    	return false;
    }
    
    // Precondició: row i col entre 0 i 8.
    public void clearCell(int row, int col) {
    	
    }
    
    public int getNumber(int row, int col) {
    	return 0;
    }
    
    public boolean isSolved() {
    	return false;
    }
}

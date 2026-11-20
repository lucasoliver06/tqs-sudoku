package model;

public class SudokuBoard {
    private int[][] grid;
    private int[][] initialGrid; // Para recordar qué números son fijos y no se pueden borrar

    public SudokuBoard(int[][] initialSetup) {
    	
    	// PRECONDICIONS
    	
    	if(initialSetup == null || initialSetup.length != 9) {
    		throw new IllegalArgumentException("La graella ha de tenir 9 files i no pot ser null");
    	}
    	
    	for(int row = 0; row < 9; row++) {
    		if(initialSetup[row] == null || initialSetup[row].length != 9) {
    			throw new IllegalArgumentException("Cada fila ha de tenir 9 columnes");
    		}
    		
    		for(int col = 0; col < 9; col++) {
    			int value = initialSetup[row][col];
    			
    			if(value < 0 || value > 9) {
    				throw new IllegalArgumentException("Els números han d'estar entre 0 i 9");
    			}
    		}
    	}
    	
    	// Inicialització de les dues matrius
    	
    	grid = new int[9][9];
    	initialGrid = new int[9][9];
    	
    	// Còpia independent de la graella inicial
    	
    	for(int row = 0; row < 9; row++) {
    		for(int col = 0; col < 9; col++) {
    			grid[row][col] = initialSetup[row][col];
    			initialGrid[row][col] = initialSetup[row][col];
    		}
    	}
    	
    	// POSTCONDICIONS
    	
    }

    // Precondició: row i col entre 0 i 8. num entre 1 i 9.
    public boolean placeNumber(int row, int col, int num) {
    	return false;
    }
    
    // Precondició: row i col entre 0 i 8.
    public void clearCell(int row, int col) {
    	
    }
    
    public int getNumber(int row, int col) {
    	return grid[row][col];
    }
    
    public boolean isSolved() {
    	return false;
    }
}

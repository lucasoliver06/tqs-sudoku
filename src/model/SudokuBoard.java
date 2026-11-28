package model;

public class SudokuBoard {
    private int[][] grid;
    private int[][] initialGrid; // Para recordar qué números son fijos y no se pueden borrar

    public SudokuBoard(int[][] initialSetup) {
    	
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
    }

    public boolean placeNumber(int row, int col, int num) {
    	
    	// PRECONDICIONS
    	if (row < 0 || row > 8 || col < 0 || col > 8) {
            throw new IllegalArgumentException("Coordenades fora dels límits");
        }
    	
    	if (num < 1 || num > 9) {
            throw new IllegalArgumentException("El número ha d'estar entre 1 i 9");
        }
    	
    	// No es poden modificar les caselles inicials
    	if(initialGrid[row][col] != 0) {
    		return false;
    	}
    	
    	grid[row][col] = num;
    	return true;    	
    }
    
    public void clearCell(int row, int col) {
    	
    	// PRECONDICIONS
    	if (row < 0 || row > 8 || col < 0 || col > 8) {
    		throw new IllegalArgumentException("Coordenades fora dels limits");
    	}
    	
    	if(initialGrid[row][col] == 0) {
    		grid[row][col] = 0;
    	}
    }
    
    public int getNumber(int row, int col) {
    	return grid[row][col];
    }
    
    public boolean isSolved() {
    	for (int row = 0; row < 9; row++) {
            for (int col = 0; col < 9; col++) {
                if (grid[row][col] == 0) {
                    return false;
                }
            }
        }

        return true;
    }
}

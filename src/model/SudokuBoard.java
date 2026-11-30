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
    	// PRECONDICIONS I INVARIANT (Disseny per Contracte)
        assert grid != null && initialGrid != null : "Invariant violat: les graelles no poden ser null";
        assert row >= 0 && row <= 8 && col >= 0 && col <= 8 : "Coordenades fora de rang (0-8)";
    	
    	return grid[row][col];
    }
    
	public boolean isSolved() {
		
		// INVARIANT (Disseny per Contracte)
        assert grid != null && initialGrid != null : "Invariant violat: les graelles no poden ser null";
	
	    for (int row = 0; row < 9; row++) {
	
	        boolean[] rowNumbers = new boolean[10];
	        boolean[] colNumbers = new boolean[10];
	        boolean[] boxNumbers = new boolean[10];
	
	        for (int col = 0; col < 9; col++) {
	
	            int rowValue = grid[row][col];
	            int colValue = grid[col][row];
	
	            int boxRow = (row / 3) * 3 + col / 3;
	            int boxCol = (row % 3) * 3 + col % 3;
	
	            int boxValue = grid[boxRow][boxCol];
	
	            // Comprovar que els numeros siguin valids
	            if (rowValue < 1 || rowValue > 9 || colValue < 1 || colValue > 9 || boxValue < 1 || boxValue > 9) {
	                return false;
	            }
	
	            // Comprovar numeros repetits
	            if (rowNumbers[rowValue] || colNumbers[colValue] || boxNumbers[boxValue]) {
	                return false;
	            }
	
	            rowNumbers[rowValue] = true;
	            colNumbers[colValue] = true;
	            boxNumbers[boxValue] = true;
	        }
	    }
	
	    return true;
	}
	
	public boolean isInitialNumber(int row, int col) {
		
		// PRECONDICIONS
	    if (row < 0 || row > 8 || col < 0 || col > 8) {
	        throw new IllegalArgumentException("Coordenades fora dels limits");
	    }
		
		return initialGrid[row][col] != 0;
	}
}

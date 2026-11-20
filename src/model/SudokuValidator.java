package model;

public class SudokuValidator {
    
    // El mètode principal que orquestra les tres comprovacions
    public boolean isValidMove(SudokuBoard board, int row, int col, int num) { 
    	
    	assert (board != null) : "El tauler no pot ser null";
        assert (row >= 0 && row <= 8) : "La fila ha d'estar entre 0 i 8";
        assert (col >= 0 && col <= 8) : "La columna ha d'estar entre 0 i 8";
        assert (num >= 1 && num <= 9) : "El número a inserir ha d'estar entre 1 i 9";
    	
    	if (board.isInitialNumber(row, col)) {
            return false;
        }
        return checkRow(board, row, num) 
            && checkCol(board, col, num) 
            && checkBox(board, row, col, num);
    }

    // DISSENY PER CONTRACTE: Asserts per garantir que row/col/num estan dins del rang 0-8 i 1-9
    public boolean checkRow(SudokuBoard board, int row, int num) { 
    	
    	assert(row >= 0 && row <= 8): "La fila ha d'estar ente 0 i 8";
    	assert(num >= 1 && num <= 9): "El valor ha de d'estar entre 1 i 9";
    	
    	for(int i = 0; i < 9; i++) {
    		if(board.getNumber(row, i) == num) {
    			return false;
    		}
    	}
    	return true;
    }
    public boolean checkCol(SudokuBoard board, int col, int num) { 
    	
    	assert (col >= 0 && col <= 8) : "La columna ha d'estar entre 0 i 8";
        assert (num >= 1 && num <= 9) : "El número a inserir ha d'estar entre 1 i 9";
    	
    	for (int i = 0; i < 9; i++) {
            if (board.getNumber(i, col) == num) {
                return false;
            }
        }
        return true;
    }
    public boolean checkBox(SudokuBoard board, int row, int col, int num) { 
    	
    	assert (row >= 0 && row <= 8) : "La fila ha d'estar entre 0 i 8";
        assert (col >= 0 && col <= 8) : "La columna ha d'estar entre 0 i 8";
        assert (num >= 1 && num <= 9) : "El número a inserir ha d'estar entre 1 i 9";
    	
    	int startRow = row - (row % 3);
    	int startCol = col - (col % 3);
    	
    	for(int i = startRow; i < startRow + 3; i++) {
    		for(int j = startCol; j < startCol + 3; j++) {
    			if(board.getNumber(i, j) == num) {
    				return false;
    			}
    		}
    	}
    	return true;
    }
}

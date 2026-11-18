package model;

public class SudokuValidator {
    
    // El mètode principal que orquestra les tres comprovacions
    public boolean isValidMove(SudokuBoard board, int row, int col, int num) { 
    	return false;
    }

    // DISSENY PER CONTRACTE: Asserts per garantir que row/col/num estan dins del rang 0-8 i 1-9
    protected boolean checkRow(SudokuBoard board, int row, int num) { 
    	
    	for(int i = 0; i < 9; i++) {
    		if(board.getNumber(row, i) == num) {
    			return false;
    		}
    	}
    	return true;
    }
    protected boolean checkCol(SudokuBoard board, int col, int num) { 
    	return false;
    }
    protected boolean checkBox(SudokuBoard board, int row, int col, int num) { 
    	return false;
    }
}

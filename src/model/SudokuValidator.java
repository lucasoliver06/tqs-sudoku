package model;

public class SudokuValidator {
    
    // El mètode principal que orquestra les tres comprovacions
    public boolean isValidMove(SudokuBoard board, int row, int col, int num) { ... }

    // DISSENY PER CONTRACTE: Asserts per garantir que row/col/num estan dins del rang 0-8 i 1-9
    protected boolean checkRow(SudokuBoard board, int row, int num) { ... }
    protected boolean checkCol(SudokuBoard board, int col, int num) { ... }
    protected boolean checkBox(SudokuBoard board, int row, int col, int num) { ... }
}

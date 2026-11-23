package controller;

import model.SudokuBoard;
import model.SudokuValidator;
import view.SudokuView;

public class GameController {
    private SudokuBoard model;
    private SudokuView view;
    private SudokuValidator validator;

    public GameController(SudokuBoard model, SudokuView view, SudokuValidator validator) {
    	this.model = model;
        this.view = view;
        this.validator = validator;
    }

    // Quan l'usuari clica un número a la pantalla
    public void handleUserInput(int row, int col, int num) {
        // 1. validator.isValidMove(...)
        // 2. Si és vàlid -> model.placeNumber(...) i view.updateCell(...)
        // 3. Si és invàlid -> view.showError(...)
    }

    public void handleClearCell(int row, int col) {  }
    
    public void checkVictoryCondition() { }
}

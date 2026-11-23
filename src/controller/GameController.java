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
    	if (validator.isValidMove(model, row, col, num)) {
            model.placeNumber(row, col, num);
            view.updateCell(row, col, num);
        } else {
            view.showError("Moviment invàlid.");
        }
    }

    public void handleClearCell(int row, int col) {  }
    
    public void checkVictoryCondition() { }
    
    public SudokuBoard getModel() {
    	return this.model;
    }
    
    public SudokuView getView() {
    	return this.view;
    }
    
    public SudokuValidator getValidator() {
    	return this.validator;
    }
}

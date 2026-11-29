package controller;

import model.SudokuBoard;
import model.SudokuValidator;
import model.SudokuRepository;
import view.SudokuView;

public class GameController {
    private SudokuBoard model;
    private SudokuView view;
    private SudokuValidator validator;
    private SudokuRepository repository;

    public GameController(SudokuBoard model, SudokuView view, SudokuValidator validator, SudokuRepository repository) {
    	this.model = model;
        this.view = view;
        this.validator = validator;
        this.repository = repository;
    }

    public void startNewGame(String difficulty) {
    	// Validar la dificultat
        if (difficulty == null || difficulty.isBlank()) {
            view.showError("Dificultat invalida.");
            return;
        }

        // Carregar la graella del repositori
        int[][] newGrid = repository.loadBoard(difficulty);

        // Comprovar que existeix una graella
        if (newGrid == null) {
            view.showError("No s'ha pogut carregar el Sudoku.");
            return;
        }

        // Crear el nou model
        this.model = new SudokuBoard(newGrid);

        // Actualitzar la vista
        view.resetBoard(newGrid);
    }

    // Quan l'usuari clica un número a la pantalla
    public void handleUserInput(int row, int col, int num) {
    	// Precondició / Invariant d'entrada (DbC)
        assert(model != null && view != null && validator != null) : "Invariant violat: model, view i validator no poden ser null";

        // 1. Validació de rangs d'entrada
        if (row < 0 || row > 8 || col < 0 || col > 8 || num < 1 || num > 9) {
            view.showError("Coordenades o número fora de rang.");
            assert(model != null && view != null && validator != null) : "Invariant violat en sortir per error de rang";
            return;
        }

        // 2. Comprovació de regles del Sudoku
        if (validator.isValidMove(model, row, col, num)) {
            model.placeNumber(row, col, num);
            view.updateCell(row, col, num);
        } else {
            view.showError("Moviment invàlid.");
        }

        // Postcondició / Invariant de sortida (DbC)
        assert(model != null && view != null && validator != null) : "Invariant violat en sortir de handleUserInput";
    }

    public void handleClearCell(int row, int col) {
        // Precondició / Invariant d'entrada (DbC)
        assert(model != null && view != null && validator != null) : "Invariant violat: model, view i validator no poden ser null";

        // 1. Validació de rangs d'entrada
        if (row < 0 || row > 8 || col < 0 || col > 8) {
            view.showError("Coordenades fora de rang.");
            assert(model != null && view != null && validator != null) : "Invariant violat en sortir per error de rang";
            return;
        }

        // 2. Esborrat de la cel·la al model i actualització de la vista (0 = buida)
        model.clearCell(row, col);
        view.updateCell(row, col, 0);

        // Postcondició / Invariant de sortida (DbC)
        assert(model != null && view != null && validator != null) : "Invariant violat en sortir de handleClearCell";
    }
    
    public void checkVictoryCondition() {
        // Precondició / Invariant d'entrada (DbC)
        assert(model != null && view != null && validator != null) : "Invariant violat: model, view i validator no poden ser null";

        if (model.isSolved()) {
            view.showVictoryScreen();
        }

        // Postcondició / Invariant de sortida (DbC)
        assert(model != null && view != null && validator != null) : "Invariant violat en sortir de checkVictoryCondition";
    }
    
    public SudokuBoard getModel() {
    	return this.model;
    }

    public SudokuRepository getRepository() {
        return this.repository;
    }
    
    public SudokuView getView() {
    	return this.view;
    }
    
    public SudokuValidator getValidator() {
    	return this.validator;
    }
}

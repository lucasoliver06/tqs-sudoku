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
    	// Precondició / Invariant d'entrada (DbC)
        assert(model != null && view != null && validator != null && repository != null)
            : "Invariant violat: les dependències del controlador no poden ser null";

        // 1. Validació de dificultat
        if (difficulty == null || difficulty.isBlank()) {
            view.showError("Dificultat invàlida.");
            assert(model != null && view != null && validator != null && repository != null)
                : "Invariant violat en sortir per dificultat invàlida";
            return;
        }

        // 2. Càrrega del tauler des del repositori
        int[][] newGrid = repository.loadBoard(difficulty);
        if (newGrid == null) {
            view.showError("No s'ha pogut carregar el tauler.");
            assert(model != null && view != null && validator != null && repository != null)
                : "Invariant violat en sortir per error de càrrega";
            return;
        }

        this.model = new SudokuBoard(newGrid);
        view.resetBoard(newGrid);
        
        this.model = new SudokuBoard(newGrid);
        view.resetBoard(newGrid);

        // 3. Si hi ha una partida guardada, restaurem només les caselles editables
        int[][] savedGrid = repository.loadSavedGame(difficulty);
        if (savedGrid != null) {
            for (int row = 0; row < 9; row++) {
                for (int col = 0; col < 9; col++) {
                    if (savedGrid[row][col] != 0 && newGrid[row][col] == 0) {
                        this.model.placeNumber(row, col, savedGrid[row][col]);
                        view.updateCell(row, col, savedGrid[row][col]);
                    }
                }
            }
        }

        // Postcondició / Invariant de sortida (DbC)
        assert(model != null && view != null && validator != null && repository != null)
            : "Invariant violat en sortir de startNewGame";
    }

    // Quan l'usuari clica un número a la pantalla
	public void handleUserInput(int row, int col, int num) {
	
	    // PRECONDICIONS
	    assert model != null && view != null && validator != null;
	
	    // Validacio de rangs
	    if (row < 0 || row > 8 || col < 0 || col > 8
	            || num < 1 || num > 9) {
	        view.showError("Coordenades o número fora de rang.");
	        return;
	    }
	
	    // Comprovar les regles del Sudoku
	    if (validator.isValidMove(model, row, col, num)) {
	
	        // Comprovar que el model accepta el moviment
	        if (model.placeNumber(row, col, num)) {
	
	            view.updateCell(row, col, num);
	
	            // Comprovar si el Sudoku esta resolt
	            checkVictoryCondition();
	
	        } else {
	            view.showError("Moviment invàlid.");
	        }
	
	    } else {
	        view.showError("Moviment invàlid.");
	    }
	
	    // POSTCONDICIONS (invariant de sortida)
	    assert model != null && view != null && validator != null;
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
    
    public boolean saveCurrentGame(String difficulty) {
    	// Precondició / Invariant d'entrada (DbC)
        assert(model != null && view != null && validator != null && repository != null)
            : "Invariant violat: les dependències del controlador no poden ser null";

        // 1. Validació de dificultat
        if (difficulty == null || difficulty.isBlank()) {
            view.showError("Dificultat invàlida.");
            assert(model != null && view != null && validator != null && repository != null)
                : "Invariant violat en sortir per dificultat invàlida";
            return false;
        }

        // 2. Extracció de la graella actual i guardat al repositori
        int[][] currentGrid = new int[9][9];
        for (int row = 0; row < 9; row++) {
            for (int col = 0; col < 9; col++) {
                currentGrid[row][col] = model.getNumber(row, col);
            }
        }

        boolean saved = repository.saveGame(difficulty, currentGrid);
        if (!saved) {
            view.showError("No s'ha pogut guardar la partida.");
        }
        
        // Postcondició / Invariant de sortida (DbC)
        assert(model != null && view != null && validator != null && repository != null)
            : "Invariant violat en sortir de saveCurrentGame";
        return saved;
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

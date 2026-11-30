package test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
import org.junit.jupiter.api.BeforeEach;
import view.SudokuView;
import org.junit.jupiter.api.Test;
import model.*;
import controller.*;	

class GameControllerTest {
	
	private SudokuBoard model;
    private MockSudokuView mockView;
    private SudokuValidator validator;
    private GameController controller;
	private MockSudokuRepository repository;
	
	@BeforeEach
    void setUp() {
		// MOCKS AMB MOCKITO
	    model = mock(SudokuBoard.class);
	    validator = mock(SudokuValidator.class);

	    // MOCKS MANUALS
	    mockView = new MockSudokuView();
	    repository = new MockSudokuRepository();

	    controller = new GameController(model, mockView, validator, repository);
    }

	@Test
	void testGameController() {
		assertEquals(model, controller.getModel());
		assertEquals(mockView, controller.getView());
		assertEquals(validator, controller.getValidator());

	}

	@Test
	void testHandleUserInput() {
		//Path Coverage amb Mockito per SudokuBoard (està en procès d0implementació) + Mock Manual SudokuView
		
		// Camí 1: Rang vàlid + Moviment vàlid -> crida placeNumber() i updateCell()
        when(validator.isValidMove(model, 0, 2, 4)).thenReturn(true);
        when(model.placeNumber(0, 2, 4)).thenReturn(true);
        controller.handleUserInput(0, 2, 4);
        verify(model, times(1)).placeNumber(0, 2, 4);
        assertTrue(mockView.updateCellCalled);
        assertFalse(mockView.showErrorCalled);
        
        // Camí 2: Rang vàlid + Moviment invàlid -> NO crida placeNumber(), crida showError()
        mockView.updateCellCalled = false;
        when(validator.isValidMove(model, 0, 0, 1)).thenReturn(false);
        controller.handleUserInput(0, 0, 1);
        verify(model, never()).placeNumber(0, 0, 1);
        assertFalse(mockView.updateCellCalled);
        assertTrue(mockView.showErrorCalled);
        
     // Camí 3: Fora de rang -> NO crida al validador ni a placeNumber(), crida showError()
        mockView.showErrorCalled = false;
        controller.handleUserInput(-1, 0, 5);
        verify(validator, never()).isValidMove(model, -1, 0, 5);
        verify(model, never()).placeNumber(-1, 0, 5);
        assertTrue(mockView.showErrorCalled);
        
     // 2. PAIRWISE TESTING I VALORS FRONTERA (row, col, num)
        
     // Cas 1: (Vàlid, Invàlid, Invàlid) -> error
        mockView.showErrorCalled = false;
        controller.handleUserInput(0, -1, 0);
        assertTrue(mockView.showErrorCalled);

        // Cas 2: (Invàlid, Vàlid, Invàlid) -> error
        mockView.showErrorCalled = false;
        controller.handleUserInput(9, 0, 10);
        assertTrue(mockView.showErrorCalled);

        // Cas 3: (Invàlid, Invàlid, Vàlid) -> error
        mockView.showErrorCalled = false;
        controller.handleUserInput(-1, 9, 5);
        assertTrue(mockView.showErrorCalled);

        // Cas 4: (Vàlid, Vàlid, Invàlid) -> error (fronteres inferior i superior de num)
        mockView.showErrorCalled = false;
        controller.handleUserInput(0, 2, 0);
        assertTrue(mockView.showErrorCalled);

        mockView.showErrorCalled = false;
        controller.handleUserInput(0, 2, 10);
        assertTrue(mockView.showErrorCalled);
        
     // Frontera superior de col aïllada (per cobrir Condition/Branch Coverage de col > 8)
        mockView.showErrorCalled = false;
        controller.handleUserInput(0, 9, 5);
        assertTrue(mockView.showErrorCalled);
        

	    // MOVIMENT REBUTJAT PEL MODEL
	
	    mockView.updateCellCalled = false;
	    mockView.showErrorCalled = false;

	    when(validator.isValidMove(model, 2, 2, 5)).thenReturn(true);
	    when(model.placeNumber(2, 2, 5)).thenReturn(false);

	    controller.handleUserInput(2, 2, 5);
	
	    assertFalse(mockView.updateCellCalled);
	    assertTrue(mockView.showErrorCalled);
	
	
	    // SUDOKU COMPLETAT DESPRES D'UN MOVIMENT
	
	    mockView.updateCellCalled = false;
	    mockView.showErrorCalled = false;
	    mockView.showVictoryCalled = false;
	
	    when(validator.isValidMove(model, 8, 8, 9)).thenReturn(true);
	    when(model.placeNumber(8, 8, 9)).thenReturn(true);
	    when(model.isSolved()).thenReturn(true);
	
	    controller.handleUserInput(8, 8, 9);
	
	    assertTrue(mockView.updateCellCalled);
	    assertFalse(mockView.showErrorCalled);
	    assertTrue(mockView.showVictoryCalled);

	}

	@Test
	void testHandleClearCell() {
        // 1. PATH COVERAGE AMB MOCKITO + MOCK MANUAL (MockSudokuView)

        // Camí 1: Coordenades vàlides (fronteres 0,0 i 8,8) -> crida clearCell() i updateCell(0)
        mockView.updateCellCalled = false;
        mockView.showErrorCalled = false;
        controller.handleClearCell(0, 0);
        verify(model, times(1)).clearCell(0, 0);
        assertTrue(mockView.updateCellCalled);
        assertFalse(mockView.showErrorCalled);

        mockView.updateCellCalled = false;
        mockView.showErrorCalled = false;
        controller.handleClearCell(8, 8);
        verify(model, times(1)).clearCell(8, 8);
        assertTrue(mockView.updateCellCalled);
        assertFalse(mockView.showErrorCalled);

        // Camí 2: Coordenades fora de rang -> no crida clearCell() ni updateCell(), crida showError()
        mockView.updateCellCalled = false;
        mockView.showErrorCalled = false;
        controller.handleClearCell(-1, 0);
        verify(model, never()).clearCell(-1, 0);
        assertFalse(mockView.updateCellCalled);
        assertTrue(mockView.showErrorCalled);

        // 2. VALORS FRONTERA I CONDITION/BRANCH COVERAGE (row, col)

        // Frontera superior de row (row > 8)
        mockView.showErrorCalled = false;
        controller.handleClearCell(9, 0);
        verify(model, never()).clearCell(9, 0);
        assertTrue(mockView.showErrorCalled);

        // Frontera inferior de col (col < 0)
        mockView.showErrorCalled = false;
        controller.handleClearCell(0, -1);
        verify(model, never()).clearCell(0, -1);
        assertTrue(mockView.showErrorCalled);

        // Frontera superior de col (col > 8) -> ERROR DETECTAT (8 és vàlid, hauria de ser 9)
        mockView.showErrorCalled = false;
        controller.handleClearCell(0, 9);
        verify(model, never()).clearCell(0, 9);
        assertTrue(mockView.showErrorCalled);
	}

	@Test
	void testCheckVictoryCondition() {
		// PATH COVERAGE I DECISION COVERAGE AMB MOCKITO + MOCK MANUAL (MockSudokuView)

		// Tauler resolt (true) -> crida isSolved() i mostra pantalla de victòria
		mockView.showVictoryCalled = false;
		when(model.isSolved()).thenReturn(true);
		controller.checkVictoryCondition();
		verify(model, times(1)).isSolved();
		assertTrue(mockView.showVictoryCalled);

		// Tauler NO resolt (false) -> crida isSolved() i NO mostra pantalla de victòria
		mockView.showVictoryCalled = false;
		reset(model);
		when(model.isSolved()).thenReturn(false);
		controller.checkVictoryCondition();
		verify(model, times(1)).isSolved();
		assertFalse(mockView.showVictoryCalled);
	}

	@Test
	void testStartNewGame() {

	    // PATH COVERAGE AMB MOCKS MANUALS

	    // PARTICIO VALIDA: CARREGA CORRECTA

	    int[][] newGrid = new int[9][9];

	    mockView.resetBoardCalled = false;
	    mockView.showErrorCalled = false;

	    repository.boardToReturn = newGrid;

	    controller.startNewGame("EASY");

	    assertEquals(1, repository.loadBoardCalls);
	    assertEquals("EASY", repository.lastLoadedDifficulty);
	    assertTrue(mockView.resetBoardCalled);
	    assertFalse(mockView.showErrorCalled);


	    // PARTICIONS D'EQUIVALENCIA INVALIDES

	    repository.reset();

	    mockView.resetBoardCalled = false;
	    mockView.showErrorCalled = false;

	    controller.startNewGame(null);

	    assertEquals(0, repository.loadBoardCalls);
	    assertFalse(mockView.resetBoardCalled);
	    assertTrue(mockView.showErrorCalled);

	    mockView.showErrorCalled = false;

	    controller.startNewGame("");

	    assertEquals(0, repository.loadBoardCalls);
	    assertTrue(mockView.showErrorCalled);

	    mockView.showErrorCalled = false;

	    controller.startNewGame("   ");

	    assertEquals(0, repository.loadBoardCalls);
	    assertTrue(mockView.showErrorCalled);


	    // PARTICIO INVALIDA: ERROR DEL REPOSITORI

	    repository.reset();

	    mockView.resetBoardCalled = false;
	    mockView.showErrorCalled = false;

	    repository.boardToReturn = null;

	    controller.startNewGame("HARD");

	    assertEquals(1, repository.loadBoardCalls);
	    assertEquals("HARD", repository.lastLoadedDifficulty);
	    assertFalse(mockView.resetBoardCalled);
	    assertTrue(mockView.showErrorCalled);


	    // CAS ESPECIAL: RECUPERACIO DE PARTIDA GUARDADA

	    repository.reset();

	    mockView.resetBoardCalled = false;
	    mockView.updateCellCalled = false;
	    mockView.showErrorCalled = false;

	    int[][] initialGrid = new int[9][9];
	    initialGrid[0][0] = 5;

	    int[][] savedGrid = new int[9][9];
	    savedGrid[0][0] = 5;
	    savedGrid[0][1] = 3;

	    repository.boardToReturn = initialGrid;
	    repository.savedBoardToReturn = savedGrid;

	    controller.startNewGame("Facil");

	    assertEquals(1, repository.loadBoardCalls);
	    assertEquals(1, repository.loadSavedGameCalls);

	    assertTrue(mockView.resetBoardCalled);
	    assertTrue(mockView.updateCellCalled);
	    assertFalse(mockView.showErrorCalled);

	    assertTrue(controller.getModel().isInitialNumber(0, 0));
	    assertFalse(controller.getModel().isInitialNumber(0, 1));
	    assertEquals(3, controller.getModel().getNumber(0, 1));
	}
	
	@Test
	void testSaveCurrentGame() {
	
	    // PATH COVERAGE AMB MOCKS MANUALS
	
	    // PARTICIO INVALIDA: CAP PARTIDA INICIADA
	
	    mockView.showErrorCalled = false;
	
	    assertFalse(controller.saveCurrentGame());
	    assertEquals(0, repository.saveGameCalls);
	    assertTrue(mockView.showErrorCalled);
	
	
	    // PARTICIO VALIDA: DESAMENT CORRECTE
	
	    repository.reset();
	    mockView.showErrorCalled = false;
	
	    int[][] initialGrid = new int[9][9];
	    initialGrid[0][0] = 5;
	
	    repository.boardToReturn = initialGrid;
	
	    controller.startNewGame("Facil");
	
	    repository.saveResult = true;
	
	    assertTrue(controller.saveCurrentGame());
	    assertEquals(1, repository.saveGameCalls);
	    assertEquals("Facil", repository.lastSavedDifficulty);
	    assertEquals(5, repository.lastSavedGrid[0][0]);
	    assertFalse(mockView.showErrorCalled);
	
	
	    // CAS ESPECIAL: CANVI DE DIFICULTAT
	
	    repository.reset();
	    mockView.showErrorCalled = false;
	
	    repository.boardToReturn = new int[9][9];
	
	    controller.startNewGame("Dificil");
	
	    repository.saveResult = true;
	
	    assertTrue(controller.saveCurrentGame());
	    assertEquals(1, repository.saveGameCalls);
	    assertEquals("Dificil", repository.lastSavedDifficulty);
	    assertFalse(mockView.showErrorCalled);
	
	
	    // CAS ESPECIAL: CARREGA FALLIDA
	    // ES CONSERVA LA DIFICULTAT ANTERIOR
	
	    repository.reset();
	
	    repository.boardToReturn = null;
	
	    controller.startNewGame("Mitjana");
	
	    assertTrue(mockView.showErrorCalled);
	
	    mockView.showErrorCalled = false;
	    repository.saveResult = true;
	
	    assertTrue(controller.saveCurrentGame());
	    assertEquals(1, repository.saveGameCalls);
	    assertEquals("Dificil", repository.lastSavedDifficulty);
	    assertFalse(mockView.showErrorCalled);
	
	
	    // PARTICIO INVALIDA: ERROR DEL REPOSITORI
	
	    repository.reset();
	    mockView.showErrorCalled = false;
	
	    repository.saveResult = false;
	
	    assertFalse(controller.saveCurrentGame());
	    assertEquals(1, repository.saveGameCalls);
	    assertEquals("Dificil", repository.lastSavedDifficulty);
	    assertTrue(mockView.showErrorCalled);
	}
}

class MockSudokuView implements SudokuView {
	
	public boolean updateCellCalled = false;
    public boolean showErrorCalled = false;
    public boolean showVictoryCalled = false;
    public boolean resetBoardCalled = false;

    @Override
    public void updateCell(int row, int col, int num) {
    	this.updateCellCalled = true;
    }

    @Override
    public void showError(String message) {
    	this.showErrorCalled = true;
    }

    @Override
    public void showVictoryScreen() {
    	this.showVictoryCalled = true;
    }

    @Override
    public void resetBoard(int[][] initialGrid) {
    	this.resetBoardCalled = true;
    }
}

class MockSudokuRepository implements SudokuRepository {

    public int[][] boardToReturn;
    public int[][] savedBoardToReturn;
    public boolean saveResult;

    public int loadBoardCalls;
    public int loadSavedGameCalls;
    public int saveGameCalls;

    public String lastLoadedDifficulty;
    public String lastSavedDifficulty;
    public int[][] lastSavedGrid;

    @Override
    public int[][] loadBoard(String difficultyLevel) {

        loadBoardCalls++;
        lastLoadedDifficulty = difficultyLevel;

        return boardToReturn;
    }

    @Override
    public int[][] loadSavedGame(String difficultyLevel) {

        loadSavedGameCalls++;

        return savedBoardToReturn;
    }

    @Override
    public boolean saveGame(String userId, int[][] currentGrid) {

        saveGameCalls++;
        lastSavedDifficulty = userId;
        lastSavedGrid = currentGrid;

        return saveResult;
    }

    public void reset() {

        boardToReturn = null;
        savedBoardToReturn = null;
        saveResult = false;

        loadBoardCalls = 0;
        loadSavedGameCalls = 0;
        saveGameCalls = 0;

        lastLoadedDifficulty = null;
        lastSavedDifficulty = null;
        lastSavedGrid = null;
    }
}


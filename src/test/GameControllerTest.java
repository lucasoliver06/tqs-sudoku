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
	private SudokuRepository repository;
	
	@BeforeEach
    void setUp() {
     // Justificació Mockito: SudokuBoard encara l'està implementant el company
        model = mock(SudokuBoard.class);
        validator = mock(SudokuValidator.class);
        mockView = new MockSudokuView(); // Mock manual (sense Mockito)
		repository = mock(SudokuRepository.class);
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
        // PATH COVERAGE I VALORS FRONTERA AMB MOCKITO (SudokuRepository) + MOCK MANUAL

        // Dificultat vàlida i repositori retorna graella -> actualitza model i vista
        int[][] newGrid = new int[9][9];
        mockView.resetBoardCalled = false;
        mockView.showErrorCalled = false;
        when(repository.loadBoard("EASY")).thenReturn(newGrid);

        controller.startNewGame("EASY");

        verify(repository, times(1)).loadBoard("EASY");
        assertTrue(mockView.resetBoardCalled);
        assertFalse(mockView.showErrorCalled);

        // Dificultat invàlida (null, buida o només espais)
        reset(repository);
        mockView.resetBoardCalled = false;
        mockView.showErrorCalled = false;
        controller.startNewGame(null);
        verify(repository, never()).loadBoard(any());
        assertFalse(mockView.resetBoardCalled);
        assertTrue(mockView.showErrorCalled);

        mockView.showErrorCalled = false;
        controller.startNewGame("");
        verify(repository, never()).loadBoard(any());
        assertTrue(mockView.showErrorCalled);

        mockView.showErrorCalled = false;
        controller.startNewGame("   ");
        verify(repository, never()).loadBoard(any());
        assertTrue(mockView.showErrorCalled);

        // Dificultat vàlida però repositori retorna null -> mostra error i NO reseteja vista
        reset(repository);
        mockView.resetBoardCalled = false;
        mockView.showErrorCalled = false;
        when(repository.loadBoard("HARD")).thenReturn(null);

        controller.startNewGame("HARD");

        verify(repository, times(1)).loadBoard("HARD");
        assertFalse(mockView.resetBoardCalled);
        assertTrue(mockView.showErrorCalled);
        
     // Partida guardada existent -> carrega tauler inicial i restaura els números de l'usuari com a editables
        reset(repository);
        mockView.resetBoardCalled = false;
        mockView.updateCellCalled = false;
        mockView.showErrorCalled = false;

        int[][] initialGrid = new int[9][9];
        initialGrid[0][0] = 5; // Pista fixa

        int[][] savedGrid = new int[9][9];
        savedGrid[0][0] = 5;   // Pista fixa
        savedGrid[0][1] = 3;   // Número posat per l'usuari

        when(repository.loadBoard("Facil")).thenReturn(initialGrid);
        when(repository.loadSavedGame("Facil")).thenReturn(savedGrid);

        controller.startNewGame("Facil");

        assertTrue(mockView.resetBoardCalled);
        assertTrue(mockView.updateCellCalled);
        assertTrue(controller.getModel().isInitialNumber(0, 0));
        assertFalse(controller.getModel().isInitialNumber(0, 1));
        assertEquals(3, controller.getModel().getNumber(0, 1));
    }
	
	@Test
	void testSaveCurrentGame() {
	
	    // PATH COVERAGE AMB MOCKITO I MOCK MANUAL
	
	    // PARTICIO INVALIDA: NO HI HA CAP PARTIDA INICIADA
	
	    mockView.showErrorCalled = false;
	
	    assertFalse(controller.saveCurrentGame());
	
	    verify(repository, never()).saveGame(any(), any());
	    assertTrue(mockView.showErrorCalled);
	
	
	    // PARTICIO VALIDA: DESAMENT CORRECTE
	
	    reset(repository);
	    mockView.showErrorCalled = false;
	
	    int[][] initialGrid = new int[9][9];
	    initialGrid[0][0] = 5;
	
	    when(repository.loadBoard("Facil"))
	        .thenReturn(initialGrid);
	
	    controller.startNewGame("Facil");
	
	    when(repository.saveGame(eq("Facil"), any(int[][].class)))
	        .thenReturn(true);
	
	    assertTrue(controller.saveCurrentGame());
	
	    verify(repository, times(1))
	        .saveGame(eq("Facil"), any(int[][].class));
	
	    assertFalse(mockView.showErrorCalled);
	
	
	    // CAS ESPECIAL: CANVI DE DIFICULTAT DE LA PARTIDA
	
	    reset(repository);
	    mockView.showErrorCalled = false;
	
	    when(repository.loadBoard("Dificil"))
	        .thenReturn(new int[9][9]);
	
	    controller.startNewGame("Dificil");
	
	    when(repository.saveGame(eq("Dificil"), any(int[][].class)))
	        .thenReturn(true);
	
	    assertTrue(controller.saveCurrentGame());
	
	    verify(repository, times(1))
	        .saveGame(eq("Dificil"), any(int[][].class));
	
	    verify(repository, never())
	        .saveGame(eq("Facil"), any(int[][].class));
	
	    assertFalse(mockView.showErrorCalled);
	
	
	    // CAS ESPECIAL: CARREGA FALLIDA D'UNA NOVA PARTIDA
	    // ES CONSERVA LA DIFICULTAT ANTERIOR
	
	    reset(repository);
	
	    when(repository.loadBoard("Mitjana")).thenReturn(null);
	
	    controller.startNewGame("Mitjana");
	
	    assertTrue(mockView.showErrorCalled);
	
	    mockView.showErrorCalled = false;
	
	    when(repository.saveGame(eq("Dificil"), any(int[][].class)))
	        .thenReturn(true);
	
	    assertTrue(controller.saveCurrentGame());
	
	    verify(repository, times(1))
	        .saveGame(eq("Dificil"), any(int[][].class));
	
	    verify(repository, never())
	        .saveGame(eq("Mitjana"), any(int[][].class));
	
	    assertFalse(mockView.showErrorCalled);
	
	
	    // PARTICIO INVALIDA: ERROR DEL REPOSITORI
	
	    reset(repository);
	    mockView.showErrorCalled = false;
	
	    when(repository.saveGame(eq("Dificil"), any(int[][].class)))
	        .thenReturn(false);
	
	    assertFalse(controller.saveCurrentGame());
	
	    verify(repository, times(1))
	        .saveGame(eq("Dificil"), any(int[][].class));
	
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

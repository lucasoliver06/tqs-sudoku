package test;

import static org.junit.jupiter.api.Assertions.*;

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
	
	@BeforeEach
    void setUp() {
        int[][] testGrid = new int[][] {
            {5, 3, 0, 0, 7, 0, 0, 0, 0},
            {6, 0, 0, 1, 9, 5, 0, 0, 0},
            {0, 9, 8, 0, 0, 0, 0, 6, 0},
            {8, 0, 0, 0, 6, 0, 0, 0, 3},
            {4, 0, 0, 8, 0, 3, 0, 0, 1},
            {7, 0, 0, 0, 2, 0, 0, 0, 6},
            {0, 6, 0, 0, 0, 0, 2, 8, 0},
            {0, 0, 0, 4, 1, 9, 0, 0, 5},
            {0, 0, 0, 0, 8, 0, 0, 7, 9}
        };

        model = new SudokuBoard(testGrid);
        mockView = new MockSudokuView();
        validator = new SudokuValidator();
        controller = new GameController(model, mockView, validator);
    }

	@Test
	void testGameController() {
		// Cas vàlid: tots els paràmetres correctes
	    assertDoesNotThrow(() -> new GameController(model, mockView, validator));

	    // Fronteres invàlides: dependències null
	    assertThrows(AssertionError.class, () -> new GameController(null, mockView, validator),
	        "Hauria de saltar l'assert si el model és null");
	    assertThrows(AssertionError.class, () -> new GameController(model, null, validator),
	        "Hauria de saltar l'assert si la vista és null");
	    assertThrows(AssertionError.class, () -> new GameController(model, mockView, null),
	        "Hauria de saltar l'assert si el validador és null");
	}
	}

	@Test
	void testHandleUserInput() {
		controller.handleUserInput(0,2,4);// Cas vàlid, (0,2) buit i 4 vàlid, ha d'actualitzar la vista
		assertTrue(mockView.updateCellCalled);
        assertFalse(mockView.showErrorCalled);
        
        controller.handleUserInput(0, 0, 1);// Cas invàlid, (0,0) és casella inicial fixa, ha de mostrar error
        assertTrue(mockView.showErrorCalled);
	}

	@Test
	void testHandleClearCell() {
		fail("Not yet implemented");
	}

	@Test
	void testCheckVictoryCondition() {
		fail("Not yet implemented");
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
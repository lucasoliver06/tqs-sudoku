package test;

import static org.junit.jupiter.api.Assertions.*;
import view.SudokuView;

import org.junit.jupiter.api.Test;

class GameControllerTest {

	@Test
	void testGameController() {
		fail("Not yet implemented");
	}

	@Test
	void testHandleUserInput() {
		fail("Not yet implemented");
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

    @Override
    public void updateCell(int row, int col, int num) {

    }

    @Override
    public void showError(String message) {

    }

    @Override
    public void showVictoryScreen() {

    }

    @Override
    public void resetBoard(int[][] initialGrid) {

    }
}
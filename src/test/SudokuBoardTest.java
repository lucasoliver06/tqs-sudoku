package test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import model.SudokuBoard;

class SudokuBoardTest {

	@Test
	void testSudokuBoard() {
		int[][] initialGrid = new int[9][9];
		
		initialGrid[0][0] = 5;
		initialGrid[4][4] = 7;
		initialGrid[8][8] = 9;
		
		SudokuBoard board = new SudokuBoard(initialGrid);
		
		assertEquals(5, board.getNumber(0, 0));
		assertEquals(7, board.getNumber(4, 4));
		assertEquals(9, board.getNumber(8, 8));
	}

	@Test
	void testPlaceNumber() {
		fail("Not yet implemented");
	}

	@Test
	void testClearCell() {
		fail("Not yet implemented");
	}

	@Test
	void testGetNumber() {
		fail("Not yet implemented");
	}

	@Test
	void testIsSolved() {
		fail("Not yet implemented");
	}

}

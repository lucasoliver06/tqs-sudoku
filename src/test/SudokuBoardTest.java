package test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import model.SudokuBoard;

class SudokuBoardTest {

	@Test
	void testSudokuBoard() {
		
		// PARTICIÓ: Graella vàlida 9x9		
		int[][] initialGrid = new int[9][9];
		
		initialGrid[0][0] = 5;	
		initialGrid[4][4] = 7;
		initialGrid[8][8] = 9;
		
		SudokuBoard board = new SudokuBoard(initialGrid);
		
		assertEquals(5, board.getNumber(0, 0));
		assertEquals(7, board.getNumber(4, 4));
		assertEquals(9, board.getNumber(8, 8));
		assertEquals(0, board.getNumber(0, 1));
		
		// PARTICIÓ: Graella null		
		assertThrows(IllegalArgumentException.class, () -> new SudokuBoard(null));
		
		// VALORS FRONTERA: Files		
		assertThrows(IllegalArgumentException.class, () -> new SudokuBoard(new int[8][9]));
		assertThrows(IllegalArgumentException.class, () -> new SudokuBoard(new int[10][9]));
		
		// VALORS FRONTERA: Columnes		
		assertThrows(IllegalArgumentException.class, () -> new SudokuBoard(new int[9][8]));
		assertThrows(IllegalArgumentException.class, () -> new SudokuBoard(new int[9][10]));
		
		// VALORS FRONTERA: 0-9		
		int[][] negativeGrid = new int[9][9];
		negativeGrid[0][0] = -1;
		
		assertThrows(IllegalArgumentException.class, () -> new SudokuBoard(negativeGrid));
		
		int[][] tooLargeGrid = new int[9][9];
		tooLargeGrid[8][8] = 10;
		
		assertThrows(IllegalArgumentException.class, () -> new SudokuBoard(tooLargeGrid));
		
		// PARTICIÓ: Fila null		
		int[][] nullRowGrid = new int[9][9];
		nullRowGrid[4] = null;
		
		assertThrows(IllegalArgumentException.class, () -> new SudokuBoard(nullRowGrid));
		
		// COMPROVACIÓ INDEPENDENT		
		initialGrid[0][0] = 8;
		
		assertEquals(5, board.getNumber(0, 0));
	}		

	@Test
	void testPlaceNumber() {
		int[][] initialGrid = new int[9][9];
	    initialGrid[0][0] = 5;

	    SudokuBoard board = new SudokuBoard(initialGrid);

	    // CAS 1: Posar un numero en una casella buida	    
	    assertTrue(board.placeNumber(0, 1, 3));
	    assertEquals(3, board.getNumber(0, 1));

	    // CAS 2: Posar un numero en una altra casella buida
	    assertTrue(board.placeNumber(4, 4, 7));
	    assertEquals(7, board.getNumber(4, 4));

	    // CAS 3: No permetre modificar una casella fixa   
	    assertFalse(board.placeNumber(0, 0, 8));
	    assertEquals(5, board.getNumber(0, 0));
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

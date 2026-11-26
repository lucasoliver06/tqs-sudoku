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
		assertEquals(0, board.getNumber(0, 1));
		
		// Comprovar que es fa una còpia independent	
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
	    
	    // CAS 4: Valor minim valid
	    assertTrue(board.placeNumber(1, 1, 1));
	    assertEquals(1, board.getNumber(1, 1));

	    // CAS 5: Valor maxim valid
	    assertTrue(board.placeNumber(1, 2, 9));
	    assertEquals(9, board.getNumber(1, 2));

	    // CAS 6: Numero inferior al minim
	    assertThrows(IllegalArgumentException.class, () -> board.placeNumber(1, 3, 0));
	    assertThrows(IllegalArgumentException.class, () -> board.placeNumber(1, 3, -1));

	    // CAS 7: Numero superior al maxim
	    assertThrows(IllegalArgumentException.class, () -> board.placeNumber(1, 3, 10));

	    // CAS 8: Fila fora dels limits
	    assertThrows(IllegalArgumentException.class, () -> board.placeNumber(-1, 1, 5));
	    assertThrows(IllegalArgumentException.class, () -> board.placeNumber(9, 1, 5));

	    // CAS 9: Columna fora dels limits
	    assertThrows(IllegalArgumentException.class, () -> board.placeNumber(1, -1, 5));
	    assertThrows(IllegalArgumentException.class, () -> board.placeNumber(1, 9, 5));

	    // CAS 10: Comprovar que els errors no modifiquen la graella
	    assertEquals(0, board.getNumber(1, 3));
	}

	@Test
	void testClearCell() {
		int[][] initialGrid = new int[9][9];
	    initialGrid[0][0] = 5;

	    SudokuBoard board = new SudokuBoard(initialGrid);

	    // CAS 1: Esborrar una casella editable
	    board.placeNumber(1, 1, 7);
	    board.clearCell(1, 1);
	    assertEquals(0, board.getNumber(1, 1));

	    // CAS 2: Intentar esborrar una casella fixa
	    board.clearCell(0, 0);
	    assertEquals(5, board.getNumber(0, 0));

	    // CAS 3: Esborrar una casella que ja esta buida
	    board.clearCell(2, 2);
	    assertEquals(0, board.getNumber(2, 2));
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

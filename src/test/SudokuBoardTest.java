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
	
	    // PARTICIONS D'EQUIVALENCIA VALIDES
	
	    // Casella editable ocupada
	    board.placeNumber(4, 4, 7);
	    board.clearCell(4, 4);
	    assertEquals(0, board.getNumber(4, 4));
	
	    // Casella fixa
	    board.clearCell(0, 0);
	    assertEquals(5, board.getNumber(0, 0));
	
	    // Casella editable buida
	    board.clearCell(2, 2);
	    assertEquals(0, board.getNumber(2, 2));
	
	
	    // VALORS FRONTERA VALIDS
	
	    // Fila minima (0)
	    board.placeNumber(0, 4, 3);
	    board.clearCell(0, 4);
	    assertEquals(0, board.getNumber(0, 4));
	
	    // Fila minima + 1 (1)
	    board.placeNumber(1, 4, 3);
	    board.clearCell(1, 4);
	    assertEquals(0, board.getNumber(1, 4));
	
	    // Fila maxima - 1 (7)
	    board.placeNumber(7, 4, 3);
	    board.clearCell(7, 4);
	    assertEquals(0, board.getNumber(7, 4));
	
	    // Fila maxima (8)
	    board.placeNumber(8, 4, 3);
	    board.clearCell(8, 4);
	    assertEquals(0, board.getNumber(8, 4));
	
	    // Columna minima (0)
	    board.placeNumber(4, 0, 3);
	    board.clearCell(4, 0);
	    assertEquals(0, board.getNumber(4, 0));
	
	    // Columna minima + 1 (1)
	    board.placeNumber(4, 1, 3);
	    board.clearCell(4, 1);
	    assertEquals(0, board.getNumber(4, 1));
	
	    // Columna maxima - 1 (7)
	    board.placeNumber(4, 7, 3);
	    board.clearCell(4, 7);
	    assertEquals(0, board.getNumber(4, 7));
	
	    // Columna maxima (8)
	    board.placeNumber(4, 8, 3);
	    board.clearCell(4, 8);
	    assertEquals(0, board.getNumber(4, 8));
	
	
	    // PARTICIONS INVALIDES I VALORS FRONTERA INVALIDS
	
	    // Fila inferior al minim (-1)
	    assertThrows(IllegalArgumentException.class,
	        () -> board.clearCell(-1, 4));
	
	    // Fila superior al maxim (9)
	    assertThrows(IllegalArgumentException.class,
	        () -> board.clearCell(9, 4));
	
	    // Columna inferior al minim (-1)
	    assertThrows(IllegalArgumentException.class,
	        () -> board.clearCell(4, -1));
	
	    // Columna superior al maxim (9)
	    assertThrows(IllegalArgumentException.class,
	        () -> board.clearCell(4, 9));
	
	
	    // CASOS ESPECIALS I POSTCONDICIONS
	
	    // Esborrar dues vegades la mateixa casella
	    board.placeNumber(3, 3, 6);
	    board.clearCell(3, 3);
	    board.clearCell(3, 3);
	    assertEquals(0, board.getNumber(3, 3));
	
	    // No modificar altres caselles
	    board.placeNumber(5, 5, 8);
	    board.placeNumber(5, 6, 9);
	    board.clearCell(5, 5);
	
	    assertEquals(0, board.getNumber(5, 5));
	    assertEquals(9, board.getNumber(5, 6));
	
	    // La casella fixa continua intacta
	    assertEquals(5, board.getNumber(0, 0));
	}

	@Test
	void testIsSolved() {
	
	    // PARTICIONS D'EQUIVALENCIA
	
	    // Sudoku buit
	    SudokuBoard emptyBoard = new SudokuBoard(new int[9][9]);
	    assertFalse(emptyBoard.isSolved());
	
	    // Sudoku complet i correcte
	    int[][] solvedGrid = {
	        {5, 3, 4, 6, 7, 8, 9, 1, 2},
	        {6, 7, 2, 1, 9, 5, 3, 4, 8},
	        {1, 9, 8, 3, 4, 2, 5, 6, 7},
	        {8, 5, 9, 7, 6, 1, 4, 2, 3},
	        {4, 2, 6, 8, 5, 3, 7, 9, 1},
	        {7, 1, 3, 9, 2, 4, 8, 5, 6},
	        {9, 6, 1, 5, 3, 7, 2, 8, 4},
	        {2, 8, 7, 4, 1, 9, 6, 3, 5},
	        {3, 4, 5, 2, 8, 6, 1, 7, 9}
	    };
	
	    SudokuBoard solvedBoard = new SudokuBoard(solvedGrid);
	    assertTrue(solvedBoard.isSolved());
	
	    // Sudoku incomplet
	    solvedGrid[4][4] = 0;
	    SudokuBoard incompleteBoard = new SudokuBoard(solvedGrid);
	    assertFalse(incompleteBoard.isSolved());
	}
}

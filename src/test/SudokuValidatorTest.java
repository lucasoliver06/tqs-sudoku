package test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import model.SudokuBoard;
import model.SudokuValidator;

class SudokuValidatorTest {
	
	private SudokuValidator validator;
	private int[][] testGrid;
	private SudokuBoard board;
	
	@BeforeEach
	void setUp() {
		validator = new SudokuValidator();
		
		testGrid = new int[][] {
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
        
        board = new SudokuBoard(testGrid);
	}

	@Test
	void testIsValidMove() {
		fail("Not yet implemented");
	}

	@Test
	void testCheckRow() {
		
		//Particions equivalents
		assertTrue(validator.checkRow(board, 0, 4));
		assertTrue(validator.checkRow(board, 4, 5));
		assertFalse(validator.checkRow(board, 0, 3));
		assertFalse(validator.checkRow(board, 4, 4));
		
		//Valors límit i frontera espai tauler
		assertTrue(validator.checkRow(board, 0, 2));
		assertTrue(validator.checkRow(board, 8, 2));

		// Fronteres invàlides amb assertThrows
		assertThrows(AssertionError.class, () -> validator.checkRow(board, -1, 2), 
		    "Hauria de saltar l'assert de fila < 0");

		assertThrows(AssertionError.class, () -> validator.checkRow(board, 9, 2), 
		    "Hauria de saltar l'assert de fila > 8");

		// Valors límit i frontera numero a insertar
		assertTrue(validator.checkRow(board, 0, 1)); // Límit inferior vàlid
		assertTrue(validator.checkRow(board, 0, 4)); // Valor mig
		assertTrue(validator.checkRow(board, 0, 9)); // Límit superior vàlid

		// Fronteres invàlides amb assertThrows
		assertThrows(AssertionError.class, () -> validator.checkRow(board, 0, 0), 
		    "Hauria de saltar l'assert de numero < 1");

		assertThrows(AssertionError.class, () -> validator.checkRow(board, 0, 10), 
		    "Hauria de saltar l'assert de numero > 9");

	}

	@Test
	void testCheckCol() {
		assertTrue(validator.checkCol(board, 0, 4));
	    assertFalse(validator.checkCol(board, 0, 5));
	}

	@Test
	void testCheckBox() {
		fail("Not yet implemented");
	}

}

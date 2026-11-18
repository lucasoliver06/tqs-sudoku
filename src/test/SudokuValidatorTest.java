package test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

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
		
		assertFalse(validator.checkRow(board, 0, 3));
		assertTrue(validator.checkRow(board, 0, 4));
	}

	@Test
	void testCheckCol() {
		fail("Not yet implemented");
	}

	@Test
	void testCheckBox() {
		fail("Not yet implemented");
	}

}

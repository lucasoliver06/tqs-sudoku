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

	    // Particions equivalents i cobertura de condicions (&&)
	    assertTrue(validator.isValidMove(board, 0, 2, 4));  // Vàlid: casella lliure i compleix les 3 regles
	    assertFalse(validator.isValidMove(board, 0, 0, 1)); // Invàlid: casella inicial fixa
	    assertFalse(validator.isValidMove(board, 0, 2, 7)); // Invàlid només per fila (el 7 és a 0,4)
	    assertFalse(validator.isValidMove(board, 0, 3, 4)); // Invàlid només per columna (el 4 és a 7,3)
	    assertFalse(validator.isValidMove(board, 0, 2, 6)); // Invàlid només per caixa (el 6 és a 1,0)

	    // Valors límit i frontera de FILA
	    assertTrue(validator.isValidMove(board, 0, 2, 1));
	    assertTrue(validator.isValidMove(board, 8, 0, 1));

	    assertThrows(AssertionError.class, () -> validator.isValidMove(board, -1, 0, 1),
	        "Hauria de saltar l'assert de fila < 0");
	    assertThrows(AssertionError.class, () -> validator.isValidMove(board, 9, 0, 1),
	        "Hauria de saltar l'assert de fila > 8");

	    // Valors límit i frontera de COLUMNA
	    assertTrue(validator.isValidMove(board, 8, 0, 1));
	    assertTrue(validator.isValidMove(board, 0, 8, 2));
	    assertFalse(validator.isValidMove(board, 8, 8, 1)); // Cantonada (8,8) és fixa

	    assertThrows(AssertionError.class, () -> validator.isValidMove(board, 0, -1, 1),
	        "Hauria de saltar l'assert de columna < 0");
	    assertThrows(AssertionError.class, () -> validator.isValidMove(board, 0, 9, 1),
	        "Hauria de saltar l'assert de columna > 8");

	    // Valors límit i frontera del NÚMERO
	    assertTrue(validator.isValidMove(board, 0, 2, 1)); // Límit inferior vàlid
	    assertTrue(validator.isValidMove(board, 0, 2, 4)); // Valor mig
	    assertTrue(validator.isValidMove(board, 0, 6, 9)); // Límit superior vàlid

	    assertThrows(AssertionError.class, () -> validator.isValidMove(board, 0, 2, 0),
	        "Hauria de saltar l'assert de numero < 1");
	    assertThrows(AssertionError.class, () -> validator.isValidMove(board, 0, 2, 10),
	        "Hauria de saltar l'assert de numero > 9");

	    // Frontera de TAULER null
	    assertThrows(AssertionError.class, () -> validator.isValidMove(null, 0, 0, 1),
	        "Hauria de saltar l'assert de tauler null");
	}

	@Test
	void testCheckRow() {
	
	    // DATA-DRIVEN TESTING
	    // Fila, numero, resultat esperat (1 = true, 0 = false)
	
	    int[][] testCases = {
	
	        // Particions d'equivalencia
	        {0, 4, 1},
	        {4, 5, 1},
	        {0, 3, 0},
	        {4, 4, 0},
	
	        // Valors frontera valids de fila
	        {0, 2, 1},
	        {1, 2, 1},
	        {7, 2, 1},
	        {8, 2, 1},
	
	        // Valors frontera valids del numero
	        {0, 1, 1},
	        {0, 2, 1},
	        {0, 8, 1},
	        {0, 9, 1}
	    };
	
	    for (int[] data : testCases) {
	
	        assertEquals(
	            data[2] == 1,
	            validator.checkRow(board, data[0], data[1]),
	            "Fila: " + data[0] + ", numero: " + data[1]
	        );
	    }
	
	    // PARTICIONS I FRONTERES INVALIDES
	
	    int[][] invalidCases = {
	        {-1, 2},
	        {9, 2},
	        {0, 0},
	        {0, 10}
	    };
	
	    for (int[] data : invalidCases) {
	
	        assertThrows(AssertionError.class,
	            () -> validator.checkRow(board, data[0], data[1]));
	    }
	    

		// LOOP TESTING: BUCLE SIMPLE
	
		// Una iteracio
		int[][] firstGrid = new int[9][9];
		firstGrid[4][0] = 5;
		assertFalse(validator.checkRow(
		    new SudokuBoard(firstGrid), 4, 5));
	
		// Dues iteracions
		int[][] secondGrid = new int[9][9];
		secondGrid[4][1] = 5;
		assertFalse(validator.checkRow(
		    new SudokuBoard(secondGrid), 4, 5));
	
		// Nombre intermedi d'iteracions
		int[][] middleGrid = new int[9][9];
		middleGrid[4][4] = 5;
		assertFalse(validator.checkRow(
		    new SudokuBoard(middleGrid), 4, 5));
	
		// N - 1 iteracions
		int[][] penultimateGrid = new int[9][9];
		penultimateGrid[4][7] = 5;
		assertFalse(validator.checkRow(
		    new SudokuBoard(penultimateGrid), 4, 5));
	
		// N iteracions amb sortida anticipada
		int[][] lastGrid = new int[9][9];
		lastGrid[4][8] = 5;
		assertFalse(validator.checkRow(
		    new SudokuBoard(lastGrid), 4, 5));
	
		// N iteracions amb finalitzacio natural
		int[][] emptyGrid = new int[9][9];
		assertTrue(validator.checkRow(
		    new SudokuBoard(emptyGrid), 4, 5));
	
		// 0 i N + 1 iteracions no son possibles amb entrades valides.
	}

	@Test
	void testCheckCol() {
	
	    // DATA-DRIVEN TESTING
	    // Columna, numero, resultat esperat (1 = true, 0 = false)
	
	    int[][] testCases = {
	
	        // Particions d'equivalencia
	        {0, 3, 1},
	        {4, 5, 1},
	        {0, 6, 0},
	        {4, 8, 0},
	
	        // Valors frontera valids de columna
	        {0, 2, 1},
	        {1, 2, 1},
	        {7, 2, 1},
	        {8, 2, 1},
	
	        // Valors frontera valids del numero
	        {0, 1, 1},
	        {0, 2, 1},
	        {0, 8, 0},
	        {0, 9, 1}
	    };
	
	    for (int[] data : testCases) {
	
	        assertEquals(
	            data[2] == 1,
	            validator.checkCol(board, data[0], data[1]),
	            "Columna: " + data[0] + ", numero: " + data[1]
	        );
	    }
	
	    // PARTICIONS I FRONTERES INVALIDES
	
	    int[][] invalidCases = {
	        {-1, 2},
	        {9, 2},
	        {0, 0},
	        {0, 10}
	    };
	
	    for (int[] data : invalidCases) {
	
	        assertThrows(AssertionError.class,
	            () -> validator.checkCol(board, data[0], data[1]));
	    }
	}	

	@Test
	void testCheckBox() {

	    // Particions equivalents (caixa inicial, caixa central i frontera entre caixes)
	    assertTrue(validator.checkBox(board, 0, 0, 4));  // No està a la caixa 0-2, 0-2
	    assertTrue(validator.checkBox(board, 4, 4, 5));  // No està a la caixa central 3-5, 3-5
	    assertFalse(validator.checkBox(board, 0, 0, 9)); // El 9 és a (2,1), dins la mateixa caixa
	    assertFalse(validator.checkBox(board, 4, 4, 6)); // El 6 és a (3,4), dins la caixa central
	    assertTrue(validator.checkBox(board, 2, 2, 1));  // El 1 és a (1,3), caixa del costat -> no ha d'afectar

	    // Valors límit i frontera de FILA (0 i 8 vàlids; -1 i 9 invàlids)
	    assertTrue(validator.checkBox(board, 0, 0, 2));
	    assertTrue(validator.checkBox(board, 8, 0, 2));

	    assertThrows(AssertionError.class, () -> validator.checkBox(board, -1, 0, 2),
	        "Hauria de saltar l'assert de fila < 0");
	    assertThrows(AssertionError.class, () -> validator.checkBox(board, 9, 0, 2),
	        "Hauria de saltar l'assert de fila > 8");

	    // Valors límit i frontera de COLUMNA (0 i 8 vàlids; -1 i 9 invàlids)
	    assertTrue(validator.checkBox(board, 0, 0, 2));
	    assertTrue(validator.checkBox(board, 0, 8, 2));
	    assertTrue(validator.checkBox(board, 8, 8, 1)); // Cantonada extrema inferior dreta

	    assertThrows(AssertionError.class, () -> validator.checkBox(board, 0, -1, 2),
	        "Hauria de saltar l'assert de columna < 0");
	    assertThrows(AssertionError.class, () -> validator.checkBox(board, 0, 9, 2),
	        "Hauria de saltar l'assert de columna > 8");

	    // Valors límit i frontera del NÚMERO a inserir (1 i 9 vàlids; 0 i 10 invàlids)
	    assertTrue(validator.checkBox(board, 0, 0, 1)); // Límit inferior vàlid
	    assertTrue(validator.checkBox(board, 0, 0, 4)); // Valor mig
	    assertTrue(validator.checkBox(board, 0, 8, 9)); // Límit superior vàlid (a la caixa 0,8 no hi ha 9)

	    assertThrows(AssertionError.class, () -> validator.checkBox(board, 0, 0, 0),
	        "Hauria de saltar l'assert de numero < 1");
	    assertThrows(AssertionError.class, () -> validator.checkBox(board, 0, 0, 10),
	        "Hauria de saltar l'assert de numero > 9");
	}

}

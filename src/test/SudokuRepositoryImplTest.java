package test;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.nio.file.Path;
import org.junit.jupiter.api.io.TempDir;

import model.SudokuRepositoryImpl;

class SudokuRepositoryImplTest {

    @TempDir
    Path tempDir;

    private SudokuRepositoryImpl repository;

    @BeforeEach
    void setUp() {
        repository = new SudokuRepositoryImpl(tempDir);
    }

	@Test
	void testLoadBoard() {
	
	    // PARTICIONS D'EQUIVALENCIA VALIDES
	    int[][] easy = repository.loadBoard("Facil");
	    int[][] medium = repository.loadBoard("Mitjana");
	    int[][] hard = repository.loadBoard("Dificil");
	
	    assertNotNull(easy);
	    assertNotNull(medium);
	    assertNotNull(hard);
	
	    // DIMENSIONS I DOMINI DELS VALORS
	    int[][][] boards = {easy, medium, hard};
	
	    for (int[][] board : boards) {
	
	        assertEquals(9, board.length);
	
	        for (int[] row : board) {
	
	            assertEquals(9, row.length);
	
	            for (int value : row) {
	                assertTrue(value >= 0 && value <= 9);
	            }
	        }
	    }
	
	    // DIFERENTS NIVELLS DE DIFICULTAT
	    int easyClues = 0;
	    int mediumClues = 0;
	    int hardClues = 0;
	
	    for (int row = 0; row < 9; row++) {
	        for (int col = 0; col < 9; col++) {
	
	            if (easy[row][col] != 0) {
	                easyClues++;
	            }
	
	            if (medium[row][col] != 0) {
	                mediumClues++;
	            }
	
	            if (hard[row][col] != 0) {
	                hardClues++;
	            }
	        }
	    }
	
	    assertTrue(easyClues > mediumClues);
	    assertTrue(mediumClues > hardClues);
	    assertTrue(hardClues > 0);
	    assertTrue(easyClues < 81);
	
	    // PARTICIONS D'EQUIVALENCIA INVALIDES
	    assertNull(repository.loadBoard("Expert"));
	    assertNull(repository.loadBoard(""));
	    assertNull(repository.loadBoard(" "));
	    assertNull(repository.loadBoard(null));
	
	    // CAS ESPECIAL: INDEPENDENCIA DELS TAULERS
	    int[][] first = repository.loadBoard("Facil");
	    int original = first[0][0];
	
	    first[0][0] = (original + 1) % 10;
	
	    int[][] second = repository.loadBoard("Facil");
	
	    assertNotSame(first, second);
	    assertEquals(original, second[0][0]);
	}
	
	@Test
    void testSaveGame() {
		int[][] grid = repository.loadSavedGame("Facil");
        grid[0][3] = 6;

        // Partició vàlida: guardar i carregar
        assertTrue(repository.saveGame("Facil", grid));
        assertEquals(6, repository.loadSavedGame("Facil")[0][3]);

        // Sobreescriure la partida guardada de la mateixa dificultat
        grid[0][3] = 2;
        assertTrue(repository.saveGame("Facil", grid));
        assertEquals(2, repository.loadSavedGame("Facil")[0][3]);
        
        // Sense partida guardada retorna null
        assertNull(repository.loadSavedGame("Dificil"));

        // Dificultats invàlides
        assertFalse(repository.saveGame(null, grid));
        assertFalse(repository.saveGame("", grid));
        assertFalse(repository.saveGame("Expert", grid));

        // Graelles invàlides (null i dimensions incorrectes)
        assertFalse(repository.saveGame("Facil", null));
        assertFalse(repository.saveGame("Facil", new int[8][9]));

        // Valors frontera fora de domini (< 0 i > 9)
        int[][] invalidLowGrid = new int[9][9];
        invalidLowGrid[0][0] = -1;
        assertFalse(repository.saveGame("Facil", invalidLowGrid));

        int[][] invalidHighGrid = new int[9][9];
        invalidHighGrid[0][0] = 10;
        assertFalse(repository.saveGame("Facil", invalidHighGrid));
    }
}

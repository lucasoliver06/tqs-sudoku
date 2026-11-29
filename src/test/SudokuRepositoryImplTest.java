package test;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import model.SudokuRepositoryImpl;

class SudokuRepositoryImplTest {

    private SudokuRepositoryImpl repository;

    @BeforeEach
    void setUp() {
        repository = new SudokuRepositoryImpl();
    }

    @Test
    void testLoadBoard() {

        // PARTICIO D'EQUIVALENCIA VALIDA
        int[][] board = repository.loadBoard("Facil");

        assertNotNull(board);
        assertEquals(9, board.length);
        assertEquals(9, board[0].length);
    }
}

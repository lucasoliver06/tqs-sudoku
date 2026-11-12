package model;

public interface SudokuRepository {
    int[][] loadBoard(String difficultyLevel);
    boolean saveGame(String userId, int[][] currentGrid);
}
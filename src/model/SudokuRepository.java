package model;

public interface SudokuRepository {
    int[][] loadBoard(String difficultyLevel);
    boolean saveGame(String userId, int[][] currentGrid);
    
    default int[][] loadSavedGame(String difficultyLevel) {
        return null;
    }
}
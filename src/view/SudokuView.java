package view;

public interface SudokuView {
    void updateCell(int row, int col, int num);
    void showError(String message);
    void showVictoryScreen();
    void resetBoard(int[][] initialGrid);
}

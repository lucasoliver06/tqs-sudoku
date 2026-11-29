package view;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.MatteBorder;

import controller.GameController;

public class SudokuSwingView extends JFrame implements SudokuView {

    private JButton[][] cells = new JButton[9][9];
    private boolean[][] fixedCells = new boolean[9][9];

    private GameController controller;

    private int selectedRow = -1;
    private int selectedCol = -1;

    private JComboBox<String> difficulty;

    public SudokuSwingView() {

        setTitle("Sudoku");
        setSize(550, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // Panell superior
        JPanel topPanel = new JPanel();

        difficulty = new JComboBox<>(
            new String[]{"Facil", "Mitjana", "Dificil"}
        );

        JButton newGameButton = new JButton("Nova partida");
        JButton saveGameButton = new JButton("Guardar partida");

        topPanel.add(new JLabel("Dificultat:"));
        topPanel.add(difficulty);
        topPanel.add(newGameButton);
        topPanel.add(saveGameButton);

        add(topPanel, BorderLayout.NORTH);

        // Tauler de Sudoku
        JPanel boardPanel = new JPanel(new GridLayout(9, 9));

        for (int row = 0; row < 9; row++) {
            for (int col = 0; col < 9; col++) {

                JButton cell = new JButton("");

                cell.setFont(new Font("Arial", Font.BOLD, 24));
                cell.setBackground(Color.WHITE);
                cell.setOpaque(true);
                cell.setFocusPainted(false);

                // Separacio dels blocs de 3x3
                cell.setBorder(new MatteBorder(
                    row % 3 == 0 ? 3 : 1,
                    col % 3 == 0 ? 3 : 1,
                    row == 8 ? 3 : 0,
                    col == 8 ? 3 : 0,
                    Color.BLACK
                ));

                final int r = row;
                final int c = col;

                cell.addActionListener(e -> selectCell(r, c));

                cells[row][col] = cell;
                boardPanel.add(cell);
            }
        }

        add(boardPanel, BorderLayout.CENTER);

        // Panell inferior
        JPanel bottomPanel = new JPanel(new BorderLayout());

        JPanel numbersPanel = new JPanel(new GridLayout(1, 9));

        for (int num = 1; num <= 9; num++) {

            JButton numberButton = new JButton(
                String.valueOf(num)
            );

            final int value = num;

            numberButton.addActionListener(e -> {
                if (controller != null
                        && selectedRow != -1
                        && selectedCol != -1) {

                    controller.handleUserInput(
                        selectedRow, selectedCol, value
                    );
                }
            });

            numbersPanel.add(numberButton);
        }

        JButton clearButton = new JButton("Esborrar casella");

        clearButton.addActionListener(e -> {
            if (controller != null
                    && selectedRow != -1
                    && selectedCol != -1) {

                controller.handleClearCell(
                    selectedRow, selectedCol
                );
            }
        });

        bottomPanel.add(numbersPanel, BorderLayout.CENTER);
        bottomPanel.add(clearButton, BorderLayout.SOUTH);

        add(bottomPanel, BorderLayout.SOUTH);

        // Iniciar una nova partida
        newGameButton.addActionListener(e -> {
            if (controller != null) {
                controller.startNewGame(
                    (String) difficulty.getSelectedItem()
                );
            }
        });
        
     // Guardar la partida actual
        saveGameButton.addActionListener(e -> {
            if (controller != null) {
                String selectedDifficulty = (String) difficulty.getSelectedItem();
                boolean saved = controller.saveCurrentGame(selectedDifficulty);
                if (saved) {
                    JOptionPane.showMessageDialog(
                        this,
                        "Partida guardada correctament (" + selectedDifficulty + ").",
                        "Guardar partida",
                        JOptionPane.INFORMATION_MESSAGE
                    );
                }
            }
        });
    }

    public void setController(GameController controller) {
        this.controller = controller;
    }

    private void selectCell(int row, int col) {

        // Recuperar el color de la casella anterior
        if (selectedRow != -1 && selectedCol != -1) {
            cells[selectedRow][selectedCol].setBackground(
                Color.WHITE
            );
        }

        selectedRow = -1;
        selectedCol = -1;

        // No seleccionar caselles fixes
        if (fixedCells[row][col]) {
            return;
        }

        selectedRow = row;
        selectedCol = col;

        cells[row][col].setBackground(
            new Color(190, 220, 255)
        );
    }

    @Override
    public void updateCell(int row, int col, int num) {

        if (num == 0) {
            cells[row][col].setText("");
        } else {
            cells[row][col].setText(String.valueOf(num));
        }
    }

    @Override
    public void showError(String message) {

        JOptionPane.showMessageDialog(
            this,
            message,
            "Error",
            JOptionPane.ERROR_MESSAGE
        );
    }

    @Override
    public void showVictoryScreen() {

        JOptionPane.showMessageDialog(
            this,
            "Felicitats! Has completat el Sudoku!",
            "Victoria",
            JOptionPane.INFORMATION_MESSAGE
        );
    }

    @Override
    public void resetBoard(int[][] initialGrid) {

        selectedRow = -1;
        selectedCol = -1;

        for (int row = 0; row < 9; row++) {
            for (int col = 0; col < 9; col++) {

                int value = initialGrid[row][col];

                fixedCells[row][col] = value != 0;

                updateCell(row, col, value);

                if (fixedCells[row][col]) {

                    cells[row][col].setBackground(
                        Color.LIGHT_GRAY
                    );

                    cells[row][col].setForeground(
                        Color.BLACK
                    );

                } else {

                    cells[row][col].setBackground(
                        Color.WHITE
                    );

                    cells[row][col].setForeground(
                        Color.BLUE
                    );
                }
            }
        }
    }
}

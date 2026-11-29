package app;

import javax.swing.SwingUtilities;

import controller.GameController;
import model.SudokuBoard;
import model.SudokuValidator;
import model.SudokuRepository;
import view.SudokuSwingView;

public class Main {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            // Repositori provisional
            SudokuRepository repository = new SudokuRepository() {

                @Override
                public int[][] loadBoard(String difficultyLevel) {

                    return new int[][] {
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
                }

                @Override
                public boolean saveGame(String userId,
                        int[][] currentGrid) {
                    return false;
                }
            };

            // MODEL
            SudokuBoard model = new SudokuBoard(
                repository.loadBoard("Facil")
            );

            SudokuValidator validator = new SudokuValidator();

            // VIEW
            SudokuSwingView view = new SudokuSwingView();

            // CONTROLLER
            GameController controller = new GameController(
                model, view, validator, repository
            );

            // Connectar la vista amb el controlador
            view.setController(controller);

            // Iniciar la primera partida
            controller.startNewGame("Facil");

            // Mostrar la finestra
            view.setVisible(true);
        });
    }
}

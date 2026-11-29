package app;

import javax.swing.SwingUtilities;

import controller.GameController;
import model.SudokuBoard;
import model.SudokuValidator;
import model.SudokuRepository;
import model.SudokuRepositoryImpl;
import view.SudokuSwingView;

public class Main {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            // Repositori real amb guardat en fitxer per dificultat
            SudokuRepository repository = new SudokuRepositoryImpl();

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
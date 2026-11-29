package model;

import java.nio.file.Path;

public class SudokuRepositoryImpl implements SudokuRepository {
	
	private final Path saveDir;

    public SudokuRepositoryImpl() {
        this(Path.of("saves"));
    }

    public SudokuRepositoryImpl(Path saveDir) {
        this.saveDir = saveDir;
    }

	@Override
	public int[][] loadBoard(String difficultyLevel) {
	
	    if (difficultyLevel == null) {
	        return null;
	    }
	
	    switch (difficultyLevel) {
	
	        case "Facil":
	            return new int[][] {
	                {5, 3, 4, 0, 7, 0, 0, 1, 0},
	                {6, 0, 0, 1, 9, 5, 0, 0, 0},
	                {0, 9, 8, 0, 0, 0, 0, 6, 0},
	                {8, 0, 0, 0, 6, 0, 0, 0, 3},
	                {4, 0, 0, 8, 0, 3, 0, 0, 1},
	                {7, 0, 0, 0, 2, 0, 0, 0, 6},
	                {0, 6, 0, 0, 0, 0, 2, 8, 0},
	                {0, 0, 0, 4, 1, 9, 0, 0, 5},
	                {0, 0, 0, 0, 8, 0, 1, 7, 9}
	            };
	
	        case "Mitjana":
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
	
	        case "Dificil":
	            return new int[][] {
	                {0, 0, 0, 0, 0, 0, 0, 1, 0},
	                {4, 0, 0, 0, 0, 0, 0, 0, 0},
	                {0, 2, 0, 0, 0, 0, 0, 0, 0},
	                {0, 0, 0, 0, 5, 0, 4, 0, 7},
	                {0, 0, 8, 0, 0, 0, 3, 0, 0},
	                {0, 0, 1, 0, 9, 0, 0, 0, 0},
	                {3, 0, 0, 4, 0, 0, 2, 0, 0},
	                {0, 5, 0, 1, 0, 0, 0, 0, 0},
	                {0, 0, 0, 8, 0, 6, 0, 0, 0}
	            };
	
	        default:
	            return null;
	    }
	}

    @Override
    public boolean saveGame(String userId, int[][] currentGrid) {
        return false;
    }
}
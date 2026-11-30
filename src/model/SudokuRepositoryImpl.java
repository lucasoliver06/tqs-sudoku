package model;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class SudokuRepositoryImpl implements SudokuRepository {
	
	private final Path saveDir;

    public SudokuRepositoryImpl() {
        this(Path.of("saves"));
    }

    public SudokuRepositoryImpl(Path saveDir) {        
     // PRECONDICIÓ / INVARIANT (Disseny per Contracte)
        assert saveDir != null : "El directori de guardat no pot ser null";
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
    public boolean saveGame(String difficultyLevel, int[][] currentGrid) {
    	if (!isValidDifficulty(difficultyLevel) || !isValidGrid(currentGrid)) {
            return false;
        }
    	
    	try {
            Files.createDirectories(saveDir);
            Path saveFile = saveDir.resolve("save_" + difficultyLevel + ".txt");

            try (BufferedWriter writer = Files.newBufferedWriter(saveFile)) {
                for (int row = 0; row < 9; row++) {
                    for (int col = 0; col < 9; col++) {
                        writer.write(String.valueOf(currentGrid[row][col]));
                        if (col < 8) {
                            writer.write(" ");
                        }
                    }
                    writer.newLine();
                }
            }
            return true;
        } catch (IOException e) {
            return false;
        }
    }
    
    private int[][] loadFromFile(Path file) {
        int[][] grid = new int[9][9];
        try (BufferedReader reader = Files.newBufferedReader(file)) {
            for (int row = 0; row < 9; row++) {
                String[] tokens = reader.readLine().trim().split("\\s+");
                for (int col = 0; col < 9; col++) {
                    grid[row][col] = Integer.parseInt(tokens[col]);
                }
            }
            return grid;
        } catch (IOException | NumberFormatException e) {
            return null;
        }
    }
    
    private boolean isValidDifficulty(String difficultyLevel) {
        return "Facil".equals(difficultyLevel)
            || "Mitjana".equals(difficultyLevel)
            || "Dificil".equals(difficultyLevel);
    }

    private boolean isValidGrid(int[][] grid) {
        if (grid == null || grid.length != 9) {
            return false;
        }
        for (int[] row : grid) {
            if (row == null || row.length != 9) {
                return false;
            }
            for (int value : row) {
                if (value < 0 || value > 9) {
                    return false;
                }
            }
        }
        return true;
    }
    
    @Override
    public int[][] loadSavedGame(String difficultyLevel) {
        if (!isValidDifficulty(difficultyLevel)) {
            return null;
        }

        Path saveFile = saveDir.resolve("save_" + difficultyLevel + ".txt");
        if (Files.exists(saveFile)) {
            return loadFromFile(saveFile);
        }
        return null;
    }
}
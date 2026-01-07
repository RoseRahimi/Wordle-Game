package wordle;

import javax.swing.*;
import java.awt.*;

/**
 * Gridview uses a jpanel to manages the layout, sizing, and coloring of grid
 * squares as words are entered during gameplay. It is a 6x5 grid of GridSquare.
 */
public class GridView extends JPanel {
    public static final int ROWS = 6;
    public static final int COLUMNS = 5;
    public static final int SPACING = 1;
    // these are the color codes for changing the grids colors based on player
    // guesses
    public static final int DARK_GREY = 0;
    public static final int GREEN = 1;
    public static final int GOLD = 2;
    private int currentRow;
    private GridSquare[][] gridSquares;// we use this to maintain pointers so
                                       // that we can paint these components

    /**
     * A constructor for layout and creating grid squares
     */
    public GridView() {
        super();
        this.configureGridView();
        this.initGridView();
    }

    /**
     * filling the grid
     */
    private void initGridView() {
        currentRow = 0;
        gridSquares = new GridSquare[ROWS][COLUMNS];
        for (int i = 0; i < ROWS; i++) {
            for (int j = 0; j < COLUMNS; j++) {
                gridSquares[i][j] = new GridSquare();
                this.add(gridSquares[i][j]);
            }
        }
    }

    /**
     * Sets up the GridLayout, dimensions, and border padding.
     */
    private void configureGridView() {
        this.setLayout(new GridLayout(ROWS, COLUMNS, SPACING, SPACING));
        // Set a fixed size for the grid view to maintain square cells
        int width = COLUMNS * GridSquare.SQUARE_SIZE + (COLUMNS - 1) * SPACING;
        int height = ROWS * GridSquare.SQUARE_SIZE + (ROWS - 1) * SPACING;
        this.setPreferredSize(new Dimension(width, height));
        this.setMinimumSize(new Dimension(width, height));
        this.setMaximumSize(new Dimension(width, height));
        // Add some padding
        this.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
    }

    /**
     * Adds a word to the grid at the current row and updates the colors based
     * on the correctness of each letter.
     * 
     * @param word
     * @param letterColors
     */
    public void addWord(char[] word, int[] letterColors) {
        for (int j = 0; j < COLUMNS; j++) {
            gridSquares[currentRow][j].setLetter(String.valueOf(word[j]));
            if (letterColors[j] == DARK_GREY) {
                gridSquares[currentRow][j].setGrey();
            } else if (letterColors[j] == GREEN) {
                gridSquares[currentRow][j].setGreen();
            } else {
                gridSquares[currentRow][j].setGold();
            }
        }
        currentRow++;
    }

}

package wordle;

import javax.swing.*;
import java.awt.*;

//import java.awt.Color;//https://docs.oracle.com/en/java/javase/17/docs/api/java.desktop/java/awt/Color.html
//this class can be used for the
/**
 * This class is in charge of a single square representation in the game.
 */
public class GridSquare extends JLabel {

    public static final int SQUARE_SIZE = 80;
    public static final int MAX_SIZE = 85;

    /**
     * A constructor: Initializes the squares with a fixed square dimensions,
     * white background, black text, light gray border and aligned text
     */
    public GridSquare() {
        super();
        // setting a fixed size here
        Dimension squareDim = new Dimension(SQUARE_SIZE, SQUARE_SIZE);
        this.setPreferredSize(squareDim);
        this.setMinimumSize(squareDim);
        this.setMaximumSize(squareDim);

        // to ensure that size will not change
        this.setSize(squareDim);

        this.setOpaque(true);
        this.setBackground(Color.WHITE);
        this.setForeground(Color.BLACK);
        this.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));

        // aligning the text to the center of square
        this.setHorizontalAlignment(SwingConstants.CENTER);
        this.setVerticalAlignment(SwingConstants.CENTER);
    }

    /**
     * Sets the letter to display in this grid square
     * 
     * @param letter
     */
    public void setLetter(String letter) {
        this.setHorizontalAlignment(SwingConstants.CENTER);
        this.setVerticalAlignment(SwingConstants.CENTER);
        this.setFont(new Font("Times New Roman", Font.BOLD, 18));
        this.setText(letter);

    }

    /**
     * Sets the background color to dark gray Used when the letter is not in the
     * secret word
     */
    public void setGrey() {

        this.setBackground(Color.DARK_GRAY);
    }

    /**
     * Sets the background color to green Used when the letter is in the correct
     * position in the secret word
     */
    public void setGreen() {
        // this color was determined using the color palete
        // https://www.w3schools.com/colors/colors_picker.asp?colorhex=955251
        this.setBackground(new Color(0, 102, 0));

    }

    /**
     * Sets the background color to gold Used when the letter is in the secret
     * word but in the wrong position
     */
    public void setGold() {
        // this color was determined using the color palete
        // https://www.w3schools.com/colors/colors_picker.asp?colorhex=955251
        this.setBackground(new Color(204, 153, 0));

    }

}

package wordle;

import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.*;

/**
 * This class is in charge of an individual representation of the key
 */
public class KeySquare extends JLabel {

    public static final int SQUARE_SIZE = 45;
    public static final int MAX_SIZE = 55;
    private MouseAdapter clickAdapter;

    /**
     * Default constructor
     */
    public KeySquare() {
        super();
        this.setOpaque(true);
        this.setBackground(Color.LIGHT_GRAY);
        this.setForeground(Color.BLACK);

        // make the key look clickable
        this.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // make sure it can receive focus and mouse events
        this.setFocusable(true);
        this.setEnabled(true);
    }

    /**
     * Set the letter for this key
     * 
     * @param letter the letter to display
     */
    public void setLetter(String letter) {
        this.setText(letter);
        this.setFont(new Font("SansSerif", Font.BOLD, 18));
        this.setHorizontalAlignment(SwingConstants.CENTER);
        this.setVerticalAlignment(SwingConstants.CENTER);

        // for normal letter keys, use standard width
        int minHeight = 45;
        int width;

        // Special handling for longer keys like "ENTER" and "BACKSPACE"
        if (letter.length() > 1) {
            FontMetrics metrics = this.getFontMetrics(getFont());
            width = metrics.stringWidth(letter) + 20; // padding for them
        } else {
            width = minHeight; // making regular letter keys square
        }

        this.setPreferredSize(new Dimension(width, minHeight));
        this.setMinimumSize(new Dimension(width, minHeight));
        this.setMaximumSize(new Dimension(width, minHeight));

        this.revalidate();
    }

    /**
     * Add click listener to this key
     * 
     * @param callback the callback to run when key is clicked
     */
    public void setClickCallback(Runnable callback) {
        // remove any existing mouse listener
        if (clickAdapter != null) {
            this.removeMouseListener(clickAdapter);
        }

        // creates a new mouse adapter that calls the callback
        clickAdapter = new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                // changes the color for feedback
                setBackground(getBackground().darker());
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                // check if release happened within component bounds
                if (contains(e.getPoint())) {
                    // execute callback only if released within bounds
                    callback.run();
                }
                // restore appearance
                setBackground(Color.LIGHT_GRAY);
            }

            @Override
            public void mouseEntered(MouseEvent e) {
                setBackground(getBackground().darker());
            }

            @Override
            public void mouseExited(MouseEvent e) {
                setBackground(Color.LIGHT_GRAY);
            }
        };

        // adds the new mouse listener
        this.addMouseListener(clickAdapter);
    }

    /**
     * Set the color to dark gray
     */
    public void setGrey() {
        this.setBackground(Color.DARK_GRAY);
    }

    /**
     * Set the color to green
     */
    public void setGreen() {
        this.setBackground(new Color(0, 102, 0));
    }

    /**
     * Set the color to gold
     */
    public void setGold() {
        this.setBackground(new Color(204, 153, 0));
    }
}

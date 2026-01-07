package wordle;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/**
 * The keyboard class organizes the keyboard in three rows with proper spacing
 * and centering, and includes special keys for ENTER and BACKSPACE functions.
 */
public class KeyboardView extends JPanel {
    public static final int DARK_GREY = 0;
    public static final int GREEN = 1;
    public static final int GOLD = 2;
    public static final int KEY_SPACING = 1;
    private HashMap<String, KeySquare> keys;

    // keyboard event listeners interface
    public interface KeyboardListener {
        void onKeyPressed(String key);
    }

    // List to store the listerner for each key
    private List<KeyboardListener> listeners = new ArrayList<>();

    /**
     * Adds a listener to receive keyboard events
     * 
     * @param listener the listener to add
     */
    public void addKeyboardListener(KeyboardListener listener) {
        if (listener != null) {
            listeners.add(listener);
        }
    }

    /**
     * Remove a listener
     * 
     * @param listener the listener to remove
     */
    public void removeKeyboardListener(KeyboardListener listener) {
        listeners.remove(listener);
    }

    /**
     * Clear all keyboard listeners this is used when the game ends so user
     * can't enter more inputs
     */
    public void clearKeyboardListeners() {
        listeners.clear();
    }

    /**
     * Notifies all listeners that a key was pressed
     * 
     * @param key the key that was pressed
     */
    private void notifyKeyPressed(String key) {
        SwingUtilities.invokeLater(() -> {
            for (KeyboardListener listener : listeners) {
                listener.onKeyPressed(key);
            }
        });
    }

    /**
     * constructs the keyboeard view
     * 
     * @param keyboard array of keys
     */
    public KeyboardView(String[] keyboard) {
        super();
        this.setOpaque(true);
        this.configureKeyboardView();
        this.initKeyboardView(keyboard);
    }

    /**
     * Configure the layout of the keyboard view
     */
    private void configureKeyboardView() {
        this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
    }

    /**
     * Initialize the keyboard with the specified keys
     * 
     * @param keyboard array of key labels
     */
    private void initKeyboardView(String[] keyboard) {
        // Defining the keyboard rows explicitly
        String[] row1 = { "Q", "W", "E", "R", "T", "Y", "U", "I", "O", "P" };
        String[] row2 = { "A", "S", "D", "F", "G", "H", "J", "K", "L" };
        String[] row3 = { "ENTER", "Z", "X", "C", "V", "B", "N", "M",
                "BACKSPACE" };

        // Combining into a 2D array for easier processing
        String[][] keyboardRows = { row1, row2, row3 };

        keys = new HashMap<String, KeySquare>();

        // Creating a panel for each row with FlowLayout for better centering
        for (int rowIndex = 0; rowIndex < keyboardRows.length; rowIndex++) {
            JPanel rowPanel = new JPanel(new FlowLayout(FlowLayout.CENTER,
                    KEY_SPACING, KEY_SPACING));
            rowPanel.setOpaque(false); // Make the panel transparent

            // Creating and add all keys for this row
            for (String letter : keyboardRows[rowIndex]) {
                final String keyLabel = letter;
                KeySquare key = new KeySquare();
                key.setLetter(keyLabel);

                // sets click callback to notify listeners
                key.setClickCallback(() -> notifyKeyPressed(keyLabel));

                keys.put(keyLabel, key);
                rowPanel.add(key);
            }

            // adds the row panel to the main panel
            this.add(rowPanel);
        }
    }

    /**
     * Update the colors of keys based on a word guess
     * 
     * @param word         the characters of the guessed word
     * @param letterColors the color codes for each letter
     */
    public void updateColors(char[] word, int[] letterColors) {
        for (int i = 0; i < word.length; i++) {
            char tempLetter = word[i];
            String keyName = String.valueOf(tempLetter).toUpperCase();

            KeySquare tempKey = keys.get(keyName);

            if (tempKey != null) { // Check to avoid NullPointerException
                if (letterColors[i] == DARK_GREY) {
                    tempKey.setGrey();
                } else if (letterColors[i] == GREEN) {
                    tempKey.setGreen();
                } else {
                    tempKey.setGold();
                }
            }
        }
    }
}

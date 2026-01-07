package wordle;

import javax.swing.*;
import java.awt.*;

/**
 * Main view container for the Wordle game
 */
public class WordleView extends JFrame {
    private GridView gridView;
    private KeyboardView keyboardView;
    private StatusView statusView;
    private WordleTextView textView;
    public static final int MAX_ATTEMPTS = 6;
    public static final int PANEL_SPACING = 1;
    public static final int JFRAME_ROWS = 3;
    public static final int JFRAME_COLUMNS = 0;
    public static final int TEXTBOX_SIZE = 20;
    public static final String[] WORDLE_KEYS = { "Q", "W", "E", "R", "T", "Y",
            "U", "I", "O", "P", "A", "S", "D", "F", "G", "H", "J", "K", "L",
            "ENTER", "Z", "X", "C", "V", "B", "N", "M", "BACKSPACE" };

    /**
     * @param keyboard array of key labels
     */
    public WordleView(String[] keyboard) {
        initWordleView(keyboard);
        setConfiguration();
    }

    /**
     * Initialize the Wordle view components
     * 
     * @param keyboard array of key labels
     */
    private void initWordleView(String[] keyboard) {
        gridView = new GridView();
        keyboardView = new KeyboardView(keyboard);
        statusView = new StatusView(MAX_ATTEMPTS);
        textView = new WordleTextView(TEXTBOX_SIZE);

        // Connect keyboard to text view by adding a keyboard listener
        keyboardView.addKeyboardListener(new KeyboardView.KeyboardListener() {
            @Override
            public void onKeyPressed(String key) {
                handleKeyPress(key);
            }
        });

        JPanel organizingPanel = new JPanel();
        organizingPanel
                .setLayout(new BoxLayout(organizingPanel, BoxLayout.Y_AXIS));
        gridView.setAlignmentX(Component.CENTER_ALIGNMENT);

        // configure the JFrame
        this.setConfiguration();
        // Use panels to wrap each component for better control
        JPanel statusPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        statusPanel.add(statusView);

        JPanel gridPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        gridPanel.add(gridView);

        JPanel keyboardPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        keyboardPanel.add(keyboardView);

        JPanel textPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        textPanel.add(textView);

        // adding the components to the main in respect with each other
        organizingPanel.add(Box.createVerticalStrut(0)); 
        organizingPanel.add(statusPanel);
        organizingPanel.add(Box.createVerticalStrut(10)); 
        organizingPanel.add(gridPanel);
        organizingPanel.add(Box.createVerticalStrut(10)); 
        organizingPanel.add(keyboardPanel);
        organizingPanel.add(Box.createVerticalStrut(10)); 
        organizingPanel.add(textPanel);
        organizingPanel.add(Box.createVerticalStrut(10)); 

        // Configuring the frame
        this.setConfiguration();
        this.add(organizingPanel);
        this.pack(); // Use pack instead of fixed size
        this.setVisible(true);
    }

    /**
     * Handle key presses from the keyboard view
     * 
     * @param key the key that was pressed
     */
    private void handleKeyPress(String key) {
        // Use invokeLater
        SwingUtilities.invokeLater(() -> {
            JTextField textField = textView.getTextField();
            String currentText = textField.getText();

            if (key.equals("ENTER")) {
                // Submit the current word by triggering the action event
                textView.submitWord();
            } else if (key.equals("BACKSPACE")) {
                // Remove the last character if text is not empty
                if (currentText.length() > 0) {
                    textView.setText(
                            currentText.substring(0, currentText.length() - 1));
                }
            } else {
                // Add the letter to the current input if there's room
                if (currentText.length() < 5) {
                    textView.setText(currentText + key);
                }
            }

            // Make sure the text field keeps focus for keyboard input
            textField.requestFocus();
        });
    }

    /**
     * Configure the main frame
     */
    private void setConfiguration() {
        // close the application when the GUI is closed
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        // set size
        this.setSize(1200, 1200);
    }

    public GridView getGridView() {
        return gridView;
    }

    public KeyboardView getKeyboardView() {
        return keyboardView;
    }

    public StatusView getStatusView() {
        return statusView;
    }

    public WordleTextView getTextView() {
        return textView;
    }
}

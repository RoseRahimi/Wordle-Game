package wordle;

import javax.swing.*;
import java.awt.event.ActionListener;

/**
 * 
 */
public class WordleTextView extends JPanel {
    private JTextField textField;

    /**
     * A contructor
     * 
     * @param size
     */
    public WordleTextView(int size) {
        textField = new JTextField(size);
        this.add(textField);
    }

    /**
     * Add an action listener for the text field
     * 
     * @param listener the action listener
     */
    public void addActionListener(ActionListener listener) {
        textField.addActionListener(listener);
    }

    /**
     * Get the text from the text field
     * 
     * @return the text
     */
    public String getText() {
        return textField.getText();
    }

    /**
     * Set the text in the text field
     * 
     * @param text the text to set
     */
    public void setText(String text) {
        textField.setText(text);
    }

    /**
     * Clear the text field
     */
    public void clear() {
        textField.setText("");
    }

    /**
     * Submit the current word by triggering the text field's action event
     */
    public void submitWord() {
        // This allows pressing enter
        textField.postActionEvent();
    }

    /**
     * Get the text field component
     * 
     * @return the text field
     */
    public JTextField getTextField() {
        return textField;
    }
}

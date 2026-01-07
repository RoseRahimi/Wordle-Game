package wordle;

import javax.swing.*;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

/**
 * WordleController is the controller class of the MVC architecture. It takes a
 * WordleModel and WordleView and handles the communication between the two so
 * that WordleModel knows nothing of WordleView and WordleView knows nothing of
 * WordleModel.
 * 
 * The MVC arhitecture used in this game was inspired by
 * https://www.youtube.com/watch?v=dTVVa2gfht8
 */

public class WordleController {

    public static final String WORDLE_GAME_DICTIONARY = "common_words.txt";
    public static final String[] WORDLE_KEYS = { "Q", "W", "E", "R", "T", "Y",
            "U", "I", "O", "P", "A", "S", "D", "F", "G", "H", "J", "K", "L",
            "ENTER", "Z", "X", "C", "V", "B", "N", "M", "BACKSPACE" };

    private WordleModel wM;
    private WordleView wV;
    private GridView gV;
    private KeyboardView kV;
    private StatusView sV;
    private WordleTextView tV;

    /**
     * A constrcutor to construct the game logic
     * 
     * @param wM
     * @param wV
     */
    public WordleController(WordleModel wM, WordleView wV) {
        this.wV = wV;
        this.wM = wM;
        this.gV = this.wV.getGridView();
        this.kV = this.wV.getKeyboardView();
        this.sV = this.wV.getStatusView();
        this.tV = this.wV.getTextView();
        this.tV.addActionListener(new WordleTextViewListener());
    }

    /**
     * 
     */
    class WordleTextViewListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            String userInput = tV.getText();
            if (wM.inputTooLong(userInput)) {
                sV.wordTooLong();
            } else if (wM.inputTooShort(userInput)) {
                sV.wordTooShort();

            } else if (!wM.isWordInDictionary(userInput)) {
                sV.wordNotInList();

            } else {
                wM.addWord(userInput);
                if (wM.isSecretWord()) {
                    char[] word = wM.getWord();
                    int[] letterColors = wM.getLetterColors();
                    gV.addWord(word, letterColors);
                    kV.updateColors(word, letterColors);
                    sV.victory();
                    // https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/EventObject.html#getSource()
                    JTextField jTextField = (JTextField) e.getSource();// cast
                                                                       // this
                    ActionListener[] listeners = jTextField
                            .getActionListeners();
                    for (ActionListener listener : listeners) {
                        jTextField.removeActionListener(listener);
                    }
                } else {
                    char[] word = wM.getWord();
                    int[] letterColors = wM.getLetterColors();
                    gV.addWord(word, letterColors);
                    kV.updateColors(word, letterColors);
                    if (wM.isWordleGameOver()) {
                        sV.gameOver(wM.getSecretWord());
                        // https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/EventObject.html#getSource()
                        JTextField jTextField = (JTextField) e.getSource();
                        ActionListener[] listeners = jTextField
                                .getActionListeners();
                        for (ActionListener listener : listeners) {
                            jTextField.removeActionListener(listener);
                        }

                    }
                }
            }

        }
    }

    /**
     * @param args
     */
    public static void main(String[] args) {
        WordleModel wordleModel = new WordleModel(WORDLE_GAME_DICTIONARY);
        WordleView wordleView = new WordleView(WORDLE_KEYS);
        WordleController wordleController = new WordleController(wordleModel,
                wordleView);
        wordleView.setVisible(true);
        String s = wordleModel.getSecretWord();
        System.out.println(s);

    }

}

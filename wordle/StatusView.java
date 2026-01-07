package wordle;

import javax.swing.*;
import java.awt.*;

/**
 * Displays the status of the game Score, attempts, the three error messages for
 * bad user input correctWord() \\ tell the player what the correct word is when
 * they lose wordNotInList() \\if word is not in dictionary we display the “Not
 * in word list” wordTooShort() \\ if fewer than 5 letters we display “Too
 * short” wordTooLong() \\if more than 5 letters we display “Too long” victory()
 * \\display “you are the winner!” message wrongGuess() - letting the user know
 * that they their guess is not correct gameOver() - displaying a game over
 * message
 *
 */
public class StatusView extends JPanel {
    // this shows the winning or losing status
    private JLabel statusLabel;
    // this shows how many attempt has player made so far
    private JLabel attemptsLabel;
    // this sows the max number of attempts
    private int maxAttempts;
    // it shows if the current attempt was successful or not
    private int currentAttempt;

    // strings for poping up the messages based on status of the game
    private static final String WORD_NOT_IN_LIST = "Not in word list";
    private static final String WORD_TOO_SHORT = "Too short";
    private static final String WORD_TOO_LONG = "Too long";
    private static final String PLAYER_WINS = "Winnner winner, chicken dinner!";
    private static final String INCORRECT_GUESS = "Try again!";

    /**
     * @param maxAttempts the constructor to start this object with the max
     *                    number of attempts set for the game and initializing
     *                    the grid view of this Status view component
     */
    public StatusView(int maxAttempts) {
        this.maxAttempts = maxAttempts;
        this.currentAttempt = 0;

        // should initialize the grid view here
        setLayout(new BorderLayout());
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        setPreferredSize(new Dimension(600, 200));

        // a label for the start of the game
        statusLabel = new JLabel(
                "Let's have some fun playing Wordle! Enter a 5 letter word.");
        statusLabel.setFont(new Font("Times New Roman", Font.BOLD, 14));
        statusLabel.setHorizontalAlignment(SwingConstants.CENTER);

        // the attepmts updates label
        attemptsLabel = new JLabel("Attempts: 0/" + maxAttempts);
        attemptsLabel.setHorizontalAlignment(SwingConstants.CENTER);

        // adding the labels in to the panel
        add(statusLabel, BorderLayout.NORTH);
        add(attemptsLabel, BorderLayout.CENTER);
    }

    /**
     * @param attempt this should keep track of the user attempts so far
     */
    public void attemptTracker(int attempt) {

        this.currentAttempt = attempt;
        // to show how many attempt has been made so far / how many attempts the
        // user have
        attemptsLabel
                .setText("Attempts: " + currentAttempt + "/" + maxAttempts);

        // the red color should be a warning for user to know only one attempt
        // left
        if (currentAttempt >= maxAttempts - 1) {
            attemptsLabel.setForeground(Color.RED);
        } else {
            attemptsLabel.setForeground(Color.BLACK);
        }

    }

    /**
     * @param message This is used to switch between massages during the game
     */
    private void displayMessage(String message) {

        statusLabel.setText(message);
        statusLabel.setForeground(Color.RED);

        // setting a 2 second time for massege to leave the screen
        Timer timer = new Timer(2000, e -> {
            statusLabel.setText("Enter a 5-letter word.");
            statusLabel.setForeground(Color.BLACK);
        });
        timer.setRepeats(false);
        timer.start();
    }

    /**
     * if the entered word is not in dictionary
     */
    public void wordNotInList() {
        displayMessage(WORD_NOT_IN_LIST);
    }

    /**
     * if the user input is too short to be a word
     */
    public void wordTooShort() {
        displayMessage(WORD_TOO_SHORT);
    }

    /**
     * if the user inout is longer than 5 letters
     */
    public void wordTooLong() {
        displayMessage(WORD_TOO_LONG);
    }

    /**
     * if they have guessed a wrong word
     */
    public void wrongGuess() {
        displayMessage(INCORRECT_GUESS);
    }

    /**
     * to display the winner message
     */
    public void victory() {
        statusLabel.setText(PLAYER_WINS);
        // displays the message in green color
        statusLabel.setForeground(new Color(0, 128, 0));
        statusLabel.setFont(new Font("Times New Roman", Font.BOLD, 36));
    }

    /**
     * @param correctWord
     */
    public void gameOver(String correctWord) {
        statusLabel.setText("Game Over! The correct word was: "
                + correctWord.toUpperCase());
        // displays the message in red color
        statusLabel.setForeground(new Color(128, 0, 0));
        statusLabel.setFont(new Font("Times New Roman", Font.BOLD, 16));
    }

    /**
     * 
     */
    public void reset() {
        statusLabel.setText("Welcome to Wordle! Enter a 5-letter word.");
        statusLabel.setForeground(Color.BLACK);
        statusLabel.setFont(new Font("Times New Roman", Font.BOLD, 14));
        currentAttempt = 0;
        attemptTracker(currentAttempt);
    }

}

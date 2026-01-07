package wordle;

import java.util.Set;

/**
 * WordleModel models a wordle game as a dictionary upon which the wordle game
 * is built, the list of current words entered by the user, and game constraints
 * such as length of the wordle words, and the number of allowed guesses, and
 * the algorithm needed to compare a users' guess against the secret word
 */

public class WordleModel {
    private static final int ROWS = 6;
    private static final int COLUMNS = 5;
    private MyDictionary dict;
    // a game only has ROWS guesses
    private WordleWord[] enteredWords;
    // maintains current row/word of the game
    private int curr;
    private WordleWord secretWord;

    /**
     * 
     * @param dictionaryFileName
     */
    public WordleModel(String dictionaryFileName) {
        dict = new MyDictionary();
        Set<String> wordPool = dict.readInDictionary(dictionaryFileName);
        if (wordPool.isEmpty()) {
            throw new IllegalArgumentException(
                    "no 5-letter words found in the dictionary.");

        } else {
            String targetWord = dict.pickAWord(wordPool);
            secretWord = new WordleWord(targetWord);

        }
        enteredWords = new WordleWord[getRows()];// 6 total words
        curr = -1;

    }

    /**
     * Adds a new word to the WordleModel
     * 
     * @param userInput must be a 5 letter word, a String of length 5
     *                  exclusively
     */
    public void addWord(String userInput) {
        if (userInput.length() != getColumns()) {
            throw new IllegalArgumentException(
                    "User input must be a 5 letter word");
        }
        if (curr < getRows() - 1) {
            curr++;
        }
        enteredWords[curr] = new WordleWord(userInput);
        // there probably is a better way to do bounds checking.

    }

    /**
     * @return String representation of the secret word
     */
    public String getSecretWord() {
        return secretWord.getWordAsString();
    }

    /**
     * Determines if the most recent guess is the secret word or no
     * 
     * @return true if the most guess is the secret word, false if its not
     */
    public boolean isSecretWord() {
        if (secretWord.equals(enteredWords[curr])) {
            return true;
        } else {
            return false;
        }
    }

    /**
     * @return true if the game has recived 6 guesses, false if not
     */
    public boolean isWordleGameOver() {
        if (curr == getRows() - 1) {
            return true;
        } else {
            return false;
        }
    }

    /**
     * @param userInput
     * @return true if the userInput word exceeds 5 letters, false if not
     */
    public boolean inputTooLong(String userInput) {
        if (userInput.length() > getColumns()) {
            return true;
        } else {
            return false;
        }
    }

    /**
     * 
     * @param userInput
     * @return true if the userInput word is less than 5 letters, false if not
     */
    public boolean inputTooShort(String userInput) {
        if (userInput.length() < getColumns()) {
            return true;
        } else {
            return false;
        }
    }

    /**
     * @param userInput
     * @return true if the userInput word is a valid word in the WordleGame
     *         dictionary, false if not
     */
    public boolean isWordInDictionary(String userInput) {
        if (dict.contains(userInput)) {
            return true;
        } else {
            return false;
        }
    }

    /**
     * @return the most recent word added to the Wordle game as an array of
     *         characters
     */
    public char[] getWord() {
        return enteredWords[curr].getWord();

    }

    /**
     * @return the letter colors of the most recent word added to the Wordle
     *         game as an array of integers where 0 = DarkGrey, 1 = Green, 2 =
     *         Gold
     */
    public int[] getLetterColors() {
        return enteredWords[curr].getColors(secretWord);

    }

    /**
     * @return the rows
     */
    public static int getRows() {
        return ROWS;
    }

    /**
     * @return the columns
     */
    public static int getColumns() {
        return COLUMNS;
    }

}

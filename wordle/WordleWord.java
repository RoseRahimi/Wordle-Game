package wordle;

import java.util.Arrays;
import java.util.HashMap;

/**
 * WordleWord class is exclusively a five letter word designed for this wordle
 * game
 */
public class WordleWord {

    public static final int WORD_LENGTH = 5;
    public static final int DARK_GREY = 0;
    public static final int GREEN = 1;
    public static final int GOLD = 2;
    private char[] word;

    /**
     * @param word
     */
    public WordleWord(String word) {
        if (word.length() != WORD_LENGTH) {
            throw new IllegalArgumentException("We only except 5 letters");
        } else {
            this.word = word.toCharArray();
        }

    }

    /**
     * @param word
     */
    public WordleWord(char[] word) {
        if (word.length != WORD_LENGTH) {
            throw new IllegalArgumentException("We only except 5 letters");
        } else {
            this.word = word;
        }
    }

    /**
     * @return the word as a char array that maintains the sequence of the
     *         characters in this WordleWord
     */
    public char[] getWord() {
        return Arrays.copyOf(word, word.length);// to maintain data integrity

    }

    /**
     * @param secretWord
     * @return return an array of letter colors, each element corresponding to a
     *         zero-based index of that letter's position in this WordleWord,
     *         where 0=DarkGrey, 1=Green, and 2=Gold.
     */
    public int[] getColors(WordleWord secretWord) {
        // this is where we encode the logic of the color stuff
        // if the letter is in the correct location it gets a green color
        // if the letter is in the secretWord but in the wrong location it gets
        // a gold color
        // if the letter is not in the secretWord it gets a DarkGrey color
        int[] colors = new int[WORD_LENGTH];
        char[] secretWordRaw = secretWord.getWord();
        // only needed during this operation so might as well free up memory
        HashMap<Character, Integer> secretWordLetters = new HashMap<>();
        int dummyValue = 1;
        // load the hashmap
        for (int i = 0; i < WORD_LENGTH; i++) {
            secretWordLetters.put(secretWordRaw[i], dummyValue);
        }
        // now compute the colors
        for (int i = 0; i < WORD_LENGTH; i++) {
            // green?
            if (this.word[i] == secretWordRaw[i]) {
                colors[i] = GREEN;
                // gold?
            } else if (secretWordLetters.containsKey(this.word[i])) {
                colors[i] = GOLD;
                // grey
            } else {
                colors[i] = DARK_GREY;
            }

        }
        return colors;

    }

    /**
     * @return this WordleWord as a String that maintains the sequence of
     *         characters in this WordleWord
     */
    public String getWordAsString() {
        return new String(word);

    }

    public String toString() {
        return getWordAsString();
    }

    /**
     * @param otherWord
     * @return true if two char types are equal
     */
    public boolean equals(WordleWord otherWord) {
        // Arrays.equals specifically supports comparing two char type arrays
        return Arrays.equals(this.word, otherWord.getWord());

    }

}

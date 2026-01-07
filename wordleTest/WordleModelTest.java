package wordle;


import org.junit.jupiter.api.BeforeEach;

import org.junit.jupiter.api.Test;

import wordle.WordleModel;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

class WordleModelTest {
    private WordleModel testWM;
    public static final int DARK_GREY = 0;
    public static final int GREEN = 1;
    public static final int GOLD = 2;

    @BeforeEach
    void setUp() {
        testWM = new WordleModel("common_words.txt");
    }
    @Test
    void testWordleModelConstructor(){
        WordleModel testConstructorInstance = new WordleModel("common_words.txt");
        assertNotNull(testConstructorInstance);//this is a pretty weak test
        assertThrows(IllegalArgumentException.class, ()-> new WordleModel("bad_dictionary.txt"));
    }

    @Test
    void addWord() {
        WordleModel testAddWord = new WordleModel("common_words.txt");
        testAddWord.addWord("words");
        char[] expected = {'w', 'o', 'r', 'd', 's'};
        char[] actual = testAddWord.getWord();
        assertTrue(Arrays.equals(expected, actual));
        testAddWord.addWord("tordz");
        expected = new char[]{'t', 'o', 'r', 'd', 'z'};
        actual = testAddWord.getWord();
        assertTrue(Arrays.equals(expected, actual));
        assertThrows(IllegalArgumentException.class, ()-> testAddWord.addWord("toLong"));


    }

    @Test
    void isSecretWord() {
        WordleModel testSecretWord = new WordleModel("common_words.txt");
        String secretWordGuess = "sings";//I verified
        // that this word is not in common_words.txt, therefore it can't be the secret word
        testSecretWord.addWord(secretWordGuess);
        String secretWord = testSecretWord.getSecretWord();
        assertFalse(testSecretWord.isSecretWord());
        //now enter the next guess as the word we know is the secret word
        testSecretWord.addWord(secretWord);
        assertTrue(testSecretWord.isSecretWord());

    }

    @Test
    void inputTooLong() {
        String tooLongWord = "wertyuiiiiio";
        assertTrue(testWM.inputTooLong(tooLongWord));
        String tooShortWord = "w";
        String justRightWord = "words";
        assertFalse(testWM.inputTooLong(justRightWord));
        assertFalse(testWM.inputTooLong(tooShortWord));

    }

    @Test
    void inputTooShort() {
        String tooShortWord = "w";
        String justRightWord = "words";
        String tooLongWord = "wertyuiiiiio";
        assertTrue(testWM.inputTooShort(tooShortWord));
        assertFalse(testWM.inputTooShort(justRightWord));
        assertFalse(testWM.inputTooShort(tooLongWord));
    }

    @Test
    void getWord() {
        testWM.addWord("words");
        char[] expected = {'w', 'o', 'r', 'd', 's'};
        assertTrue(Arrays.equals(expected, testWM.getWord()) );
    }

    @Test
    void getLetterColors() {
        //not sure how to do the other combos in WordleWordTest without building another
        //algorithm
        int[] expected2 = {GREEN, GREEN, GREEN, GREEN, GREEN};
        String guess = testWM.getSecretWord();
        testWM.addWord(guess);
        int[] actual2 = testWM.getLetterColors();
        assertTrue(Arrays.equals(expected2, actual2));
    }
    @Test
    void isWordleGameOver() {
        assertFalse(testWM.isWordleGameOver());
        testWM.addWord("words");
        testWM.addWord("wordz");
        testWM.addWord("sdrow");
        testWM.addWord("sdrow");
        testWM.addWord("words");
        assertFalse(testWM.isWordleGameOver());
        testWM.addWord("sdrow");
        assertTrue(testWM.isWordleGameOver());
    }

    @Test
    void main() {
    }
}
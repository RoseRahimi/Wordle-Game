package wordle;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import wordle.WordleWord;

import org.junit.jupiter.api.Assertions;

import java.util.Arrays; 

import static org.junit.jupiter.api.Assertions.*;
/** 
 This is the test class for WordleWord.java, and it runs on JUnit 5.9.1*/
class WordleWordTest {
    private WordleWord testWord;
    public static final int DARK_GREY = 0;
    public static final int GREEN = 1;
    public static final int GOLD = 2;

    @BeforeEach
    void setUp() {
        testWord = new WordleWord("words");
    }

//    @AfterEach
//    void tearDown() {
//    }
    @Test
    void testConstructors() {
        //constructor with string parameter
        String emptyString = "";
        String tooShortString = "hi";
        String tooLongString = "ob0aiurbv";
        String justRightString = "words";
        assertThrows(IllegalArgumentException.class, () -> new WordleWord(emptyString));
        assertThrows(IllegalArgumentException.class, () -> new WordleWord(tooShortString));
        assertThrows(IllegalArgumentException.class, () -> new WordleWord(tooLongString));
        WordleWord testWord2 = new WordleWord(justRightString);
        assertEquals(justRightString, testWord2.getWordAsString());

        //constructor with char array parameter
        char[] tooShort = {'a', 'r', 't', 't'};
        char[] tooLong = {'a', 'r', 't', 't', 'i', 'c'};
        char[] justRight = {'w', 'o', 'r', 'd', 's'};
        assertThrows(IllegalArgumentException.class, () -> new WordleWord(tooShort));
        assertThrows(IllegalArgumentException.class, () -> new WordleWord(tooLong));
        WordleWord testWord3 = new WordleWord(justRight);
        assertEquals(String.valueOf(testWord3.getWord()), String.valueOf(justRight));

    }
    @Test
    void getWordAsString() {
        //all done
        assertEquals("words", testWord.getWordAsString());

    }

    @Test
    void getWord() {
        //nothing more needed here
        char[] expected = {'w', 'o', 'r', 'd', 's'};
        assertTrue(Arrays.equals(expected, testWord.getWord()) );
    }

    @Test
    void getColors() {
        //combo 1
        int[] expected = {GOLD, GOLD, GOLD, GREEN, DARK_GREY};
        WordleWord testSecretWord = new WordleWord("rzodw");
        int[] actual = testWord.getColors(testSecretWord);
        assertTrue(Arrays.equals(expected, actual));
        //combo 2
        int[] expected2 = {GREEN, GREEN, GREEN, GREEN, GREEN};
        WordleWord testSecretWord2 = new WordleWord("words");
        int[] actual2 = testWord.getColors(testSecretWord2);
        assertTrue(Arrays.equals(expected2, actual2));
        //combo 3
        int[] expected3 = {DARK_GREY, DARK_GREY, DARK_GREY, DARK_GREY, DARK_GREY};
        WordleWord testSecretWord3 = new WordleWord("zzzzz");
        int[] actual3 = testWord.getColors(testSecretWord3);
        assertTrue(Arrays.equals(expected3, actual3));
        //last combo
        int[] expected4 = {GOLD, GOLD, GREEN, GOLD, GOLD};
        WordleWord testSecretWord4 = new WordleWord("sdrow");
        int[] actual4 = testWord.getColors(testSecretWord4);
        assertTrue(Arrays.equals(expected4, actual4));

    }

    @Test
    void testToString() {
        assertEquals("words", testWord.toString());

    }

    @Test
    void testEquals() {
        WordleWord testWord2 = new WordleWord("words");
        WordleWord testWord3 = new WordleWord("wordz");
        assertTrue(testWord.equals(testWord2));
        assertFalse(testWord.equals(testWord3));
    }
}
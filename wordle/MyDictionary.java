package wordle;

import java.util.HashSet;
import java.util.Random;
import java.util.Scanner;
import java.util.Set;
import java.io.File;
import java.io.FileNotFoundException;

/**
 * This MyDictionary class Handles loading a dictionary of words, validating
 * words, and picking a random target word.
 */
public class MyDictionary {

    private Set<String> words;
    // a set of 5 letter words to make the process of randomly picking a word
    // easier
    private Set<String> targetWords;

    private String pickedWord;
    private Random random;

    /**
     * A constructor to initialize the instance vars
     */
    public MyDictionary() {
        words = new HashSet<>();
        targetWords = new HashSet<>();

        random = new Random();
        pickedWord = "";
    }

    /**
     * @param filename This method read in e dictionary keep all the dictionary
     *                 words in "words" set and keeps the 5 letter words in
     *                 "targetWord" set which will be for picking up a random
     *                 word for the game
     * @return targetWords
     */
    public Set<String> readInDictionary(String filename) {
        try {
            Scanner scanner = new Scanner(new File(filename));
            while (scanner.hasNextLine()) {
                String word = scanner.nextLine().trim().toLowerCase();

                // add to general dictionary
                words.add(word);

                // if its a 5 letter word, add to the target word set
                if (word.length() == 5) {
                    targetWords.add(word);
                }
            }
            scanner.close();

        } catch (FileNotFoundException e) {
            System.err.println("Dictionary file not found: " + e.getMessage());
        }

        return targetWords;
    }

    /**
     * @param word checks the given word against the "words" set which is the
     *             general dictionary with all words
     * @return true if the word exist and false if not
     */
    public boolean contains(String word) {
        return words.contains(word.toLowerCase());
    }

    /**
     * @param targetSet Using java random finda random number between 0 and the
     *                  set size and then iterate through the set keeping track
     *                  of the count with currentIndex variable once it hits the
     *                  random index in iteration it returns the word as the
     *                  picked word for the game.
     * @return the pickedword for each Game
     */
    public String pickAWord(Set<String> targetSet) {
        if (targetSet == null || targetSet.isEmpty()) {
            throw new IllegalArgumentException(
                    "Word set cannot be null or empty");
        }

        // get a random number between 0 and set size
        int randomIndex = random.nextInt(targetSet.size());

        // iterate to the random index
        int currentIndex = 0;
        for (String word : targetSet) {
            if (currentIndex == randomIndex) {
                pickedWord = word;
                return pickedWord;
            }
            currentIndex++;
        }

        return pickedWord;
    }

    /**
     * a gtter method for accessing the pickedWord
     * 
     * @return pickedWord
     */
    public String getPickedWord() {
        return pickedWord;
    }

    /**
     * @param word returns the pickedWord in lower case
     */
    public void setPickedWord(String word) {

        pickedWord = word.toLowerCase();
    }

    /**
     * @return the size of Dictionary
     */
    public int size() {
        return words.size();
    }

    /**
     * @return the size for the 5-letter words set
     */
    public int targetSetSize() {
        return targetWords.size();
    }

    @Override
    public String toString() {
        return "Dict [total words=" + words.size() + ", five-letter words="
                + targetWords.size() + ", picked word="
                + (pickedWord.isEmpty() ? "none" : pickedWord) + "]";
    }

}

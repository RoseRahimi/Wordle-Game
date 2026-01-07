package wordle;

/**
 * This class is responsible for bringing the whole parts of the game together
 * and running it
 */
public class WordleGame {

    public static final String WORDLE_GAME_DICTIONARY = "common_words.txt";

    public static final String[] WORDLE_KEYS = { "Q", "W", "E", "R", "T", "Y",
            "U", "I", "O", "P", "A", "S", "D", "F", "G", "H", "J", "K", "L",
            "ENTER", "Z", "X", "C", "V", "B", "N", "M", "BACKSPACE" };

    /**
     * here is where the magic happens
     * 
     * @param args
     */
    public static void main(String[] args) {
        WordleModel wordleModel = new WordleModel(WORDLE_GAME_DICTIONARY);
        WordleView wordleView = new WordleView(WORDLE_KEYS);
        WordleController wordleController = new WordleController(wordleModel,
                wordleView);
        wordleView.setVisible(true);
    }
}

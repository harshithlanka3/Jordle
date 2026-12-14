import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class WordsTest {
    @Test void answersArePlayable() {
        assertFalse(Words.list.isEmpty());
        for (String word : Words.list) {
            assertTrue(word.matches("[a-z]{5}"), word);
            assertArrayEquals(new String[]{"green", "green", "green", "green", "green"},
                    Words.score(word, word));
        }
    }

    @Test void exactMatchesTakePrecedence() {
        assertArrayEquals(new String[]{"green", "gold", "darkgray", "darkgray", "green"},
                Words.score("apple", "allee"));
    }

    @Test void misplacedLettersAreCountedOnce() {
        assertArrayEquals(new String[]{"gold", "darkgray", "darkgray", "darkgray", "darkgray"},
                Words.score("crane", "eelsy"));
    }
}

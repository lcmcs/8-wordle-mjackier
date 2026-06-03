
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class RegExTests {

    @Test
    public void testProperName() {
        assertTrue(RegExChallenge.properName("Bob"));
        assertTrue(RegExChallenge.properName("Smith"));

        assertFalse(RegExChallenge.properName("bob"));
        assertFalse(RegExChallenge.properName("BOB"));
        assertFalse(RegExChallenge.properName("J0ey"));
    }

    @Test
    public void testInteger() {
        assertTrue(RegExChallenge.integer("12"));
        assertTrue(RegExChallenge.integer("-34.5"));
        assertTrue(RegExChallenge.integer("0.0230"));

        assertFalse(RegExChallenge.integer("023"));
        assertFalse(RegExChallenge.integer("43."));
        assertFalse(RegExChallenge.integer("12a3"));
    }

    @Test
    public void testAncestor() {
        assertTrue(RegExChallenge.ancestor("father"));
        assertTrue(RegExChallenge.ancestor("great-great-grandmother"));
        assertTrue(RegExChallenge.ancestor("FATHER"));

        assertFalse(RegExChallenge.ancestor("brother"));
        assertFalse(RegExChallenge.ancestor("great grandmother"));
    }

    @Test
    public void testPalindrome() {
        assertTrue(RegExChallenge.palindrome("asdfggfdsa"));
        assertTrue(RegExChallenge.palindrome("ASDFGgfdsA"));

        assertFalse(RegExChallenge.palindrome("asdfgfdsa"));
        assertFalse(RegExChallenge.palindrome("asdfgghjkl"));
    }

    @Test
    public void testWordleMatches() {
        List<WordleResponse> round1 = Arrays.asList(
                new WordleResponse('T', 0, LetterResponse.WRONG_LETTER),
                new WordleResponse('R', 1, LetterResponse.WRONG_LETTER),
                new WordleResponse('A', 2, LetterResponse.WRONG_LETTER),
                new WordleResponse('I', 3, LetterResponse.WRONG_LETTER),
                new WordleResponse('N', 4, LetterResponse.WRONG_LETTER)
        );

        List<WordleResponse> round2 = Arrays.asList(
                new WordleResponse('U', 0, LetterResponse.WRONG_LOCATION),
                new WordleResponse('C', 1, LetterResponse.WRONG_LOCATION),
                new WordleResponse('H', 2, LetterResponse.WRONG_LOCATION),
                new WordleResponse('G', 3, LetterResponse.WRONG_LOCATION),
                new WordleResponse('O', 4, LetterResponse.WRONG_LOCATION)
        );

        List<List<WordleResponse>> history = Arrays.asList(round1, round2);
        List<String> matches = RegExChallenge.wordleMatches(history);

        assertTrue(matches.contains("GOUCH"));

        assertFalse(matches.contains("TRAIN"));
        assertFalse(matches.contains("UCHGO"));
    }
}
import java.util.*;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class RegExChallenge {

    static final List<String> allWords = Arrays.asList(
            "COUGH", "CHAPS", "GOUCH", "TOUCH", "TRAIN", "SHLEP", "HOUSE", "CLONE"
    );

    public static boolean properName(String s) {
        return Pattern.matches("^[A-Z][a-z]+$", s);
    }

    public static boolean integer(String s) {
        return Pattern.matches("^[+-]?(0|[1-9]\\d*)(\\.\\d+)?$", s);
    }

    public static boolean ancestor(String s) {
        return Pattern.compile("^((great-)*)(grand)?(father|mother)$", Pattern.CASE_INSENSITIVE)
                .matcher(s).matches();
    }

    public static boolean palindrome(String s) {
        return Pattern.compile("^([a-z])([a-z])([a-z])([a-z])([a-z])\\5\\4\\3\\2\\1$", Pattern.CASE_INSENSITIVE)
                .matcher(s).matches();
    }

    public static List<String> wordleMatches(List<List<WordleResponse>> structuralResponses) {
        List<WordleResponse> flatResponses = structuralResponses.stream()
                .flatMap(List::stream)
                .collect(Collectors.toList());

        Set<Character> grayLetters = new HashSet<>();
        Set<Character> yellowLetters = new HashSet<>();
        char[] greenPattern = {'.', '.', '.', '.', '.'};

        Map<Integer, Set<Character>> negativePositions = new HashMap<>();
        for (int i = 0; i < 5; i++) {
            negativePositions.put(i, new HashSet<>());
        }

        List<String> exactGuesses = new ArrayList<>();
        for (List<WordleResponse> round : structuralResponses) {
            StringBuilder word = new StringBuilder();
            round.stream().sorted(Comparator.comparingInt(r -> r.index)).forEach(r -> word.append(r.c));
            exactGuesses.add(word.toString());
        }

        for (WordleResponse r : flatResponses) {
            if (r.resp == LetterResponse.CORRECT_LOCATION) {
                greenPattern[r.index] = r.c;
            } else if (r.resp == LetterResponse.WRONG_LOCATION) {
                yellowLetters.add(r.c);
                negativePositions.get(r.index).add(r.c);
            }
        }

        for (WordleResponse r : flatResponses) {
            if (r.resp == LetterResponse.WRONG_LETTER) {
                boolean isUsedElsewhere = yellowLetters.contains(r.c) || new String(greenPattern).indexOf(r.c) >= 0;
                if (!isUsedElsewhere) {
                    grayLetters.add(r.c);
                } else {
                    negativePositions.get(r.index).add(r.c);
                }
            }
        }

        StringBuilder yellowLookahead = new StringBuilder();
        for (char yellow : yellowLetters) {
            yellowLookahead.append("(?=.*").append(yellow).append(")");
        }

        StringBuilder positionalPattern = new StringBuilder("^");
        for (int i = 0; i < 5; i++) {
            if (greenPattern[i] != '.') {
                positionalPattern.append(greenPattern[i]);
            } else {
                Set<Character> excludedForSlot = new HashSet<>(grayLetters);
                excludedForSlot.addAll(negativePositions.get(i));

                if (!excludedForSlot.isEmpty()) {
                    positionalPattern.append("[^");
                    for (char c : excludedForSlot) {
                        positionalPattern.append(c);
                    }
                    positionalPattern.append("]");
                } else {
                    positionalPattern.append(".");
                }
            }
        }
        positionalPattern.append("$");

        String masterRegexString = "^" + yellowLookahead.toString() + positionalPattern.toString();
        Pattern wordleRegex = Pattern.compile(masterRegexString, Pattern.CASE_INSENSITIVE);

        List<String> results = new ArrayList<>();
        for (String word : allWords) {
            if (wordleRegex.matcher(word).matches() && !exactGuesses.contains(word.toUpperCase())) {
                results.add(word);
            }
        }
        return results;
    }
}
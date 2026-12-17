import java.util.HashMap;
import java.util.Map;

public class Translator {
    private Map<String, String> dictionary;

    public Translator() {
        this.dictionary = new HashMap<>();
    }

    public void addWordPair(String englishWord, String ukrainianWord) {
        dictionary.put(englishWord.toLowerCase(), ukrainianWord.toLowerCase());
    }

    public String translatePhrase(String phrase) {
        if (phrase == null || phrase.trim().isEmpty()) {
            return "";
        }

        String[] words = phrase.toLowerCase().trim().split("\\s+");
        StringBuilder translatedPhrase = new StringBuilder();

        for (String word : words) {
            String translation = dictionary.getOrDefault(word, word);
            translatedPhrase.append(translation).append(" ");
        }

        return translatedPhrase.toString().trim();
    }

    public Map<String, String> getDictionary() {
        return dictionary;
    }
}
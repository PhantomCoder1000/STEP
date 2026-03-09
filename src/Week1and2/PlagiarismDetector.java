package Week1and2;

import java.util.*;

public class PlagiarismDetector {
    // Stores the n-gram as the key and its frequency as the value
    private Map<String, Integer> nGrams = new HashMap<>();

    public void processDocument(String doc, int n) {
        String[] words = doc.toLowerCase().split("\\s+");

        // Loop to extract every possible sequence of n words
        for (int i = 0; i <= words.length - n; i++) {
            StringBuilder ngram = new StringBuilder();
            for (int j = 0; j < n; j++) {
                ngram.append(words[i + j]).append(" ");
            }
            String key = ngram.toString().trim();
            nGrams.put(key, nGrams.getOrDefault(key, 0) + 1);
        }
    }

    public static void main(String[] args) {
        PlagiarismDetector pd = new PlagiarismDetector();

        String doc = "hello world hello world";
        int n = 2; // Looking for 2-word sequences (bi-grams)

        pd.processDocument(doc, n);

        System.out.println("N-grams processed:");
        for (Map.Entry<String, Integer> entry : pd.nGrams.entrySet()) {
            System.out.println("Sequence: '" + entry.getKey() + "' | Frequency: " + entry.getValue());
        }
    }
}
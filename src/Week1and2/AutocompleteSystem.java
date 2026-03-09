package Week1and2;

import java.util.*;
import java.util.stream.Collectors;

public class AutocompleteSystem {
    private Map<String, Integer> dictionary = new HashMap<>();

    public void addQuery(String query) {
        dictionary.put(query, dictionary.getOrDefault(query, 0) + 1);
    }

    public List<String> getSuggestions(String prefix) {
        return dictionary.keySet().stream()
                .filter(q -> q.startsWith(prefix))
                .sorted((a, b) -> dictionary.get(b).compareTo(dictionary.get(a))) // Sort by frequency DESC
                .limit(5) // Suggest top 5
                .collect(Collectors.toList());
    }

    public static void main(String[] args) {
        AutocompleteSystem ac = new AutocompleteSystem();
        ac.addQuery("apple");
        ac.addQuery("app");
        ac.addQuery("apply");
        ac.addQuery("apricot");
        ac.addQuery("apple"); // Adding 'apple' again to increase frequency

        System.out.println("Top suggestions for 'ap': " + ac.getSuggestions("ap"));
    }
}
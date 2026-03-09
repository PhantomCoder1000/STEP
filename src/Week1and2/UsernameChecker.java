package Week1and2;

import java.util.*;

public class UsernameChecker {
    private Set<String> takenUsernames = new HashSet<>();
    private Map<String, Integer> attemptFrequency = new HashMap<>();

    public boolean checkAvailability(String username) {
        attemptFrequency.put(username, attemptFrequency.getOrDefault(username, 0) + 1);
        return !takenUsernames.contains(username);
    }

    public List<String> suggestAlternatives(String username) {
        List<String> suggestions = new ArrayList<>();
        int i = 1;
        while (suggestions.size() < 3) {
            String alt = username + i++;
            if (!takenUsernames.contains(alt)) suggestions.add(alt);
        }
        return suggestions;
    }

    public String getMostAttempted() {
        return Collections.max(attemptFrequency.entrySet(), Map.Entry.comparingByValue()).getKey();
    }

    public static void main(String[] args) {
        UsernameChecker system = new UsernameChecker();

        // Setup: Pre-fill some taken names
        system.takenUsernames.add("alice");
        system.takenUsernames.add("bob");

        // Test Case: Check availability
        String testUser = "alice";
        if (system.checkAvailability(testUser)) {
            System.out.println(testUser + " is available.");
        } else {
            System.out.println(testUser + " is taken.");
            System.out.println("Suggestions: " + system.suggestAlternatives(testUser));
        }

        // Test Case: Frequency tracking
        system.checkAvailability("charlie");
        system.checkAvailability("charlie");
        system.checkAvailability("bob");

        System.out.println("Most attempted username: " + system.getMostAttempted());
    }
}
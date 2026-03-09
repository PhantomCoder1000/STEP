package Week1and2;

import java.util.*;

public class AnalyticsDashboard {
    private Map<String, Integer> pageViews = new HashMap<>();
    private Map<String, Set<String>> uniqueVisitors = new HashMap<>();

    // Process a page view event
    public void trackVisit(String url, String userId) {
        // Increment page views
        pageViews.put(url, pageViews.getOrDefault(url, 0) + 1);

        // Track unique visitor using a Set
        uniqueVisitors.computeIfAbsent(url, k -> new HashSet<>()).add(userId);
    }

    public void printStats() {
        System.out.println("--- Traffic Statistics ---");
        for (String url : pageViews.keySet()) {
            System.out.println("Page: " + url +
                    " | Total Views: " + pageViews.get(url) +
                    " | Unique Visitors: " + uniqueVisitors.get(url).size());
        }
    }

    public static void main(String[] args) {
        AnalyticsDashboard ad = new AnalyticsDashboard();

        // Simulating incoming traffic
        ad.trackVisit("/home", "user1");
        ad.trackVisit("/home", "user2");
        ad.trackVisit("/home", "user1"); // Repeat visitor
        ad.trackVisit("/products", "user3");

        ad.printStats();
    }
}
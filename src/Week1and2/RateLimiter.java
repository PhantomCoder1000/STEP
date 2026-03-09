package Week1and2;

import java.util.*;

public class RateLimiter {
    // Stores the last time we refilled and how many tokens remain
    private static class Bucket {
        int tokens;
        long lastRefill;

        Bucket(int capacity) {
            this.tokens = capacity;
            this.lastRefill = System.currentTimeMillis();
        }
    }

    private Map<String, Bucket> clients = new HashMap<>();
    private final int CAPACITY = 10; // Max requests
    private final long REFILL_RATE_MS = 60000; // Refill every minute

    public synchronized boolean allowRequest(String clientId) {
        Bucket bucket = clients.computeIfAbsent(clientId, k -> new Bucket(CAPACITY));

        // Refill logic based on time passed
        long now = System.currentTimeMillis();
        if (now - bucket.lastRefill > REFILL_RATE_MS) {
            bucket.tokens = CAPACITY;
            bucket.lastRefill = now;
        }

        if (bucket.tokens > 0) {
            bucket.tokens--;
            return true;
        }
        return false;
    }

    public static void main(String[] args) {
        RateLimiter rl = new RateLimiter();
        String clientId = "client_001";

        for (int i = 0; i < 12; i++) {
            if (rl.allowRequest(clientId)) {
                System.out.println("Request " + (i + 1) + ": Allowed");
            } else {
                System.out.println("Request " + (i + 1) + ": Denied (Rate limited)");
            }
        }
    }
}
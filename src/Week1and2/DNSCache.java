package Week1and2;

import java.util.*;

public class DNSCache {
    // Nested class to hold the IP and the time it expires
    private static class CacheEntry {
        String ip;
        long expiryTime;

        CacheEntry(String ip, long ttlSeconds) {
            this.ip = ip;
            this.expiryTime = System.currentTimeMillis() + (ttlSeconds * 1000);
        }

        boolean isExpired() {
            return System.currentTimeMillis() > expiryTime;
        }
    }

    private Map<String, CacheEntry> cache = new HashMap<>();

    public void put(String domain, String ip, long ttlSeconds) {
        cache.put(domain, new CacheEntry(ip, ttlSeconds));
    }

    public String resolve(String domain) {
        CacheEntry entry = cache.get(domain);
        if (entry == null) return "Cache Miss";
        if (entry.isExpired()) {
            cache.remove(domain); // Clean up expired data
            return "Cache Expired";
        }
        return entry.ip;
    }

    public static void main(String[] args) throws InterruptedException {
        DNSCache dns = new DNSCache();

        // Cache entry with a 2-second TTL
        dns.put("google.com", "8.8.8.8", 2);

        System.out.println("Resolve immediately: " + dns.resolve("google.com"));

        System.out.println("Waiting 3 seconds...");
        Thread.sleep(3000);

        System.out.println("Resolve after TTL: " + dns.resolve("google.com"));
    }
}
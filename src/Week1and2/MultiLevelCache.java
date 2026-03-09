package Week1and2;

import java.util.*;

public class MultiLevelCache {
    private final int L1_CAPACITY = 3;
    // LinkedHashMap with accessOrder=true enables LRU (Least Recently Used)
    private LinkedHashMap<String, String> l1 = new LinkedHashMap<>(L1_CAPACITY, 0.75f, true) {
        protected boolean removeEldestEntry(Map.Entry<String, String> eldest) {
            return size() > L1_CAPACITY;
        }
    };
    private Map<String, String> l2 = new HashMap<>();

    public void putL2(String key, String value) { l2.put(key, value); }

    public String get(String key) {
        if (l1.containsKey(key)) {
            System.out.println("L1 Hit: " + key);
            return l1.get(key);
        }
        if (l2.containsKey(key)) {
            System.out.println("L1 Miss, L2 Hit: " + key);
            String val = l2.get(key);
            l1.put(key, val); // Promote to L1
            return val;
        }
        return "Cache Miss (Fetch from L3 Database)";
    }

    public static void main(String[] args) {
        MultiLevelCache cache = new MultiLevelCache();
        cache.putL2("video_1", "StreamData_1");
        cache.putL2("video_2", "StreamData_2");
        cache.putL2("video_3", "StreamData_3");
        cache.putL2("video_4", "StreamData_4");

        System.out.println("Result: " + cache.get("video_1")); // L2 Hit, promotes to L1
        System.out.println("Result: " + cache.get("video_1")); // L1 Hit
        System.out.println("Result: " + cache.get("video_5")); // Cache Miss
    }
}
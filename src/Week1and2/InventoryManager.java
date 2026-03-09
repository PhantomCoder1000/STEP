package Week1and2;

import java.util.concurrent.ConcurrentHashMap;

public class InventoryManager {
    private ConcurrentHashMap<String, Integer> stock = new ConcurrentHashMap<>();

    // Updated to return a boolean so the UI/user knows if the purchase worked
    public boolean purchase(String id) {
        // compute returns the new value, or null if the key is absent
        Integer result = stock.computeIfPresent(id, (k, v) -> v > 0 ? v - 1 : v);

        // If result is null, the item doesn't exist. If result is 0, it was already out of stock.
        return result != null && result >= 0 && stock.get(id) >= 0;
    }

    public void addStock(String id, int quantity) {
        stock.put(id, quantity);
    }

    public static void main(String[] args) {
        InventoryManager im = new InventoryManager();

        // Setup initial inventory
        im.addStock("laptop", 1);

        System.out.println("Attempting first purchase...");
        if (im.purchase("laptop")) {
            System.out.println("Success! Laptop purchased.");
        } else {
            System.out.println("Failed! Out of stock.");
        }

        System.out.println("Attempting second purchase (should fail)...");
        if (im.purchase("laptop")) {
            System.out.println("Success! Laptop purchased.");
        } else {
            System.out.println("Failed! Item is out of stock.");
        }

        System.out.println("Final stock level: " + im.stock.get("laptop"));
    }
}
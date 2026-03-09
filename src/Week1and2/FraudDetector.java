package Week1and2;

import java.util.*;

public class FraudDetector {
    // Finds all unique pairs of transactions that equal the target amount
    public void detectSuspiciousPairs(int[] transactions, int target) {
        Map<Integer, Integer> seenTransactions = new HashMap<>();
        List<String> suspiciousPairs = new ArrayList<>();

        for (int amount : transactions) {
            int complement = target - amount;

            // Check if the complement exists in our map
            if (seenTransactions.containsKey(complement)) {
                suspiciousPairs.add(amount + " + " + complement + " = " + target);
            }

            // Mark this amount as seen
            seenTransactions.put(amount, seenTransactions.getOrDefault(amount, 0) + 1);
        }

        System.out.println("Suspicious patterns detected: " + suspiciousPairs);
    }

    public static void main(String[] args) {
        FraudDetector fd = new FraudDetector();
        int[] tx = {100, 200, 300, 400, 500};
        int target = 600;

        System.out.println("Scanning transactions for target sum " + target + "...");
        fd.detectSuspiciousPairs(tx, target);
    }
}
import java.util.HashMap;
import java.util.Map;

public class LongestWellPerformingInterval {

    public int longestWPI(int[] hours) {
        Map<Integer, Integer> firstIndex = new HashMap<>();
        int balance = 0;
        int longest = 0;

        for (int i = 0; i < hours.length; i++) {
            balance += hours[i] > 8 ? 1 : -1;
            if (balance > 0) {
                longest = i + 1;
            } else {
                // A prefix below this balance must first pass through balance - 1.
                Integer start = firstIndex.get(balance - 1);
                if (start != null) {
                    longest = Math.max(longest, i - start);
                }
            }
            firstIndex.putIfAbsent(balance, i);
        }

        return longest;
    }
}

// Time Complexity: O(n) expected
// Space Complexity: O(n)

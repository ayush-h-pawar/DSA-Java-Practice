import java.util.HashMap;
import java.util.Map;

public class FixedDifferenceSubsequence {

    public int longestSubsequence(int[] arr, int difference) {
        Map<Long, Integer> lengths = new HashMap<>();
        int best = 0;

        for (long value : arr) {
            // A subsequence ending here must extend one ending at value - difference.
            int length = lengths.getOrDefault(value - difference, 0) + 1;
            lengths.put(value, length);
            best = Math.max(best, length);
        }
        return best;
    }
}

// Time Complexity: O(n) expected
// Space Complexity: O(n)

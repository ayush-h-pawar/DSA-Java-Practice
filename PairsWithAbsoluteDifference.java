import java.util.HashMap;
import java.util.Map;

public class PairsWithAbsoluteDifference {

    // k is nonnegative.
    public int countKDifference(int[] nums, int k) {
        Map<Long, Integer> seen = new HashMap<>();
        int pairs = 0;
        for (long value : nums) {
            pairs += seen.getOrDefault(value - k, 0);
            if (k != 0) {
                pairs += seen.getOrDefault(value + k, 0);
            }
            seen.merge(value, 1, Integer::sum);
        }
        return pairs;
    }
}

// Time Complexity: O(n) expected
// Space Complexity: O(n)

import java.util.HashMap;
import java.util.Map;

public class LongestHarmoniousSubsequence {

    public int findLHS(int[] nums) {
        Map<Integer, Integer> counts = new HashMap<>();
        for (int value : nums) {
            counts.merge(value, 1, Integer::sum);
        }

        int best = 0;
        for (Map.Entry<Integer, Integer> entry : counts.entrySet()) {
            int value = entry.getKey();
            if (value == Integer.MAX_VALUE) {
                continue;
            }
            Integer nextCount = counts.get(value + 1);
            if (nextCount != null) {
                best = Math.max(best, entry.getValue() + nextCount);
            }
        }
        return best;
    }
}

// Time Complexity: O(n) expected
// Space Complexity: O(n)

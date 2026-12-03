import java.util.Arrays;

public class SmallestRangeAfterAdjustment {

    public int smallestRangeII(int[] nums, int k) {
        int[] sorted = nums.clone();
        Arrays.sort(sorted);

        int first = sorted[0];
        int last = sorted[sorted.length - 1];
        int best = last - first;

        // Try increasing a sorted prefix and decreasing the remaining suffix.
        for (int split = 1; split < sorted.length; split++) {
            int low = Math.min(first + k, sorted[split] - k);
            int high = Math.max(sorted[split - 1] + k, last - k);
            best = Math.min(best, high - low);
        }

        return best;
    }
}

// Time Complexity: O(n log n)
// Space Complexity: O(n)

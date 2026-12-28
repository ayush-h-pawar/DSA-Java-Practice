import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class DistinctPairAverages {

    // The array has even length.
    public int distinctAverages(int[] nums) {
        int[] sorted = nums.clone();
        Arrays.sort(sorted);
        Set<Long> sums = new HashSet<>();
        for (int left = 0, right = sorted.length - 1; left < right; left++, right--) {
            // Two averages are equal exactly when their pair sums are equal.
            sums.add((long) sorted[left] + sorted[right]);
        }
        return sums.size();
    }
}

// Time Complexity: O(n log n)
// Space Complexity: O(n)

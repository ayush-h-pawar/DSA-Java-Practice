import java.util.HashSet;
import java.util.Set;

public class MaximumErasureValue {

    // The input contains only positive integers.
    public int maximumUniqueSubarray(int[] nums) {
        Set<Integer> window = new HashSet<>();
        int left = 0;
        int sum = 0;
        int best = 0;

        for (int value : nums) {
            while (window.contains(value)) {
                int outgoing = nums[left++];
                window.remove(outgoing);
                sum -= outgoing;
            }
            window.add(value);
            sum += value;
            best = Math.max(best, sum);
        }
        return best;
    }
}

// Time Complexity: O(n) expected
// Space Complexity: O(n)

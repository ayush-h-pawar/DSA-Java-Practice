import java.util.HashSet;
import java.util.Set;

public class LargestPositiveWithNegative {

    public int findMaxK(int[] nums) {
        Set<Integer> negatives = new HashSet<>();
        for (int value : nums) {
            if (value < 0) {
                negatives.add(value);
            }
        }

        int best = -1;
        for (int value : nums) {
            if (value > best && value > 0 && negatives.contains(-value)) {
                best = value;
            }
        }
        return best;
    }
}

// Time Complexity: O(n) expected
// Space Complexity: O(n)

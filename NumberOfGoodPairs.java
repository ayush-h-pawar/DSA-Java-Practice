import java.util.HashMap;
import java.util.Map;

public class NumberOfGoodPairs {

    public int numIdenticalPairs(int[] nums) {
        Map<Integer, Integer> seen = new HashMap<>();
        int pairs = 0;
        for (int value : nums) {
            int previous = seen.getOrDefault(value, 0);
            pairs += previous;
            seen.put(value, previous + 1);
        }
        return pairs;
    }
}

// Time Complexity: O(n) expected
// Space Complexity: O(n)

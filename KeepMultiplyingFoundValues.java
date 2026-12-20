import java.util.HashSet;
import java.util.Set;

public class KeepMultiplyingFoundValues {

    // The array and starting value are positive, and the result fits in an int.
    public int findFinalValue(int[] nums, int original) {
        Set<Integer> present = new HashSet<>();
        for (int value : nums) {
            present.add(value);
        }

        while (present.contains(original)) {
            original *= 2;
        }
        return original;
    }
}

// Time Complexity: O(n) expected
// Space Complexity: O(n)

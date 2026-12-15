import java.util.Arrays;

public class MaximumFullBags {

    public int maximumBags(int[] capacity, int[] rocks, int additionalRocks) {
        int[] missing = new int[capacity.length];
        for (int i = 0; i < missing.length; i++) {
            missing[i] = capacity[i] - rocks[i];
        }
        Arrays.sort(missing);

        int full = 0;
        for (int needed : missing) {
            if (needed > additionalRocks) {
                break;
            }
            additionalRocks -= needed;
            full++;
        }
        return full;
    }
}

// Time Complexity: O(n log n)
// Space Complexity: O(n)

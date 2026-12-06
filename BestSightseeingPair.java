public class BestSightseeingPair {

    // A valid pair uses two distinct indices, with the earlier index first.
    public int maxScoreSightseeingPair(int[] values) {
        int bestLeft = values[0];
        int best = Integer.MIN_VALUE;

        for (int right = 1; right < values.length; right++) {
            best = Math.max(best, bestLeft + values[right] - right);
            // Track the largest values[left] + left for subsequent pairs.
            bestLeft = Math.max(bestLeft, values[right] + right);
        }
        return best;
    }
}

// Time Complexity: O(n)
// Space Complexity: O(1)

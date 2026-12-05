public class TeemoPoisonDuration {

    // Attack times are in nondecreasing order.
    public int findPoisonedDuration(int[] timeSeries, int duration) {
        if (timeSeries.length == 0) {
            return 0;
        }

        int total = duration;
        for (int i = 1; i < timeSeries.length; i++) {
            // Count only the part before the next attack resets the duration.
            total += Math.min(duration, timeSeries[i] - timeSeries[i - 1]);
        }
        return total;
    }
}

// Time Complexity: O(n)
// Space Complexity: O(1)

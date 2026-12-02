import java.util.Arrays;
import java.util.Comparator;
import java.util.PriorityQueue;

public class MaximumTeamPerformance {

    private static final int MOD = 1_000_000_007;

    public int maxPerformance(int n, int[] speed, int[] efficiency, int k) {
        int[][] engineers = new int[n][2];
        for (int i = 0; i < n; i++) {
            engineers[i][0] = efficiency[i];
            engineers[i][1] = speed[i];
        }
        Arrays.sort(engineers, Comparator.comparingInt((int[] engineer) -> engineer[0]).reversed());

        PriorityQueue<Integer> fastest = new PriorityQueue<>();
        long speedSum = 0;
        long best = 0;

        for (int[] engineer : engineers) {
            int currentSpeed = engineer[1];
            fastest.add(currentSpeed);
            speedSum += currentSpeed;
            if (fastest.size() > k) {
                speedSum -= fastest.remove();
            }

            // All retained engineers meet this efficiency threshold.
            best = Math.max(best, speedSum * engineer[0]);
        }
        return (int) (best % MOD);
    }
}

// Time Complexity: O(n log(n + 1))
// Space Complexity: O(n)

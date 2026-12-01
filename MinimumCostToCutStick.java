import java.util.Arrays;

public class MinimumCostToCutStick {

    // Cuts are distinct positions strictly between zero and length.
    public int minCost(int length, int[] cuts) {
        int[] positions = new int[cuts.length + 2];
        System.arraycopy(cuts, 0, positions, 1, cuts.length);
        Arrays.sort(positions, 1, positions.length - 1);
        positions[positions.length - 1] = length;

        int[][] cost = new int[positions.length][positions.length];
        for (int span = 2; span < positions.length; span++) {
            for (int left = 0; left + span < positions.length; left++) {
                int right = left + span;
                int best = Integer.MAX_VALUE;
                for (int first = left + 1; first < right; first++) {
                    best = Math.min(best, cost[left][first] + cost[first][right]);
                }
                cost[left][right] = positions[right] - positions[left] + best;
            }
        }
        return cost[0][positions.length - 1];
    }
}

// Time Complexity: O((m + 1)^3), where m is the number of cuts
// Space Complexity: O((m + 1)^2)

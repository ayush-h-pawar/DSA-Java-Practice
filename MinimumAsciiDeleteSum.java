public class MinimumAsciiDeleteSum {

    public int minimumDeleteSum(String first, String second) {
        if (first.length() < second.length()) {
            return minimumDeleteSum(second, first);
        }

        int[] cost = new int[second.length() + 1];
        for (int j = 1; j < cost.length; j++) {
            cost[j] = cost[j - 1] + second.charAt(j - 1);
        }

        for (int i = 0; i < first.length(); i++) {
            char left = first.charAt(i);
            int diagonal = cost[0];
            cost[0] += left;
            for (int j = 1; j < cost.length; j++) {
                char right = second.charAt(j - 1);
                int above = cost[j];
                cost[j] = left == right
                        ? diagonal
                        : Math.min(above + left, cost[j - 1] + right);
                diagonal = above;
            }
        }
        return cost[second.length()];
    }
}

// Time Complexity: O(m * n + m + n)
// Space Complexity: O(min(m, n) + 1)

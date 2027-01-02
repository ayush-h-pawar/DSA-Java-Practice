public class MinimumCandyPurchaseCost {

    public int minimumCost(int[] cost) {
        int[] sorted = cost.clone();
        java.util.Arrays.sort(sorted);
        int total = 0;
        // Buy the two most expensive remaining candies and take the third free.
        for (int i = sorted.length - 1; i >= 0; i--) {
            if ((sorted.length - 1 - i) % 3 != 2) {
                total += sorted[i];
            }
        }
        return total;
    }
}

// Time Complexity: O(n log n)
// Space Complexity: O(n)

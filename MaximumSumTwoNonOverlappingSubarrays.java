public class MaximumSumTwoNonOverlappingSubarrays {

    // Both lengths are positive, and their sum is at most nums.length.
    public int maxSumTwoNoOverlap(int[] nums, int firstLen, int secondLen) {
        int[] prefix = new int[nums.length + 1];
        for (int i = 0; i < nums.length; i++) {
            prefix[i + 1] = prefix[i] + nums[i];
        }

        return Math.max(bestInOrder(prefix, firstLen, secondLen),
                bestInOrder(prefix, secondLen, firstLen));
    }

    private int bestInOrder(int[] prefix, int leftLen, int rightLen) {
        int bestLeft = Integer.MIN_VALUE;
        int bestTotal = Integer.MIN_VALUE;
        for (int end = leftLen + rightLen; end < prefix.length; end++) {
            int start = end - rightLen;
            // The left window ending just before start becomes eligible now.
            bestLeft = Math.max(bestLeft, prefix[start] - prefix[start - leftLen]);
            bestTotal = Math.max(bestTotal, bestLeft + prefix[end] - prefix[start]);
        }
        return bestTotal;
    }
}

// Time Complexity: O(n)
// Space Complexity: O(n)

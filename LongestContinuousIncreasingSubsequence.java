public class LongestContinuousIncreasingSubsequence {

    public int findLengthOfLCIS(int[] nums) {
        int current = 0;
        int best = 0;

        for (int i = 0; i < nums.length; i++) {
            if (i == 0 || nums[i] <= nums[i - 1]) {
                current = 1;
            } else {
                current++;
            }
            best = Math.max(best, current);
        }
        return best;
    }
}

// Time Complexity: O(n)
// Space Complexity: O(1)

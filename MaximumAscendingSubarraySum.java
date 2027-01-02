public class MaximumAscendingSubarraySum {

    public int maxAscendingSum(int[] nums) {
        int best = nums[0];
        int sum = nums[0];
        for (int i = 1; i < nums.length; i++) {
            sum = nums[i] > nums[i - 1] ? sum + nums[i] : nums[i];
            best = Math.max(best, sum);
        }
        return best;
    }
}

// Time Complexity: O(n)
// Space Complexity: O(1)

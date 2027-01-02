public class NeitherMinimumNorMaximum {

    public int findNonMinOrMax(int[] nums) {
        // The array contains distinct integers.
        if (nums.length < 3) {
            return -1;
        }
        int a = nums[0];
        int b = nums[1];
        int c = nums[2];
        // The median of any three distinct values is inside the full range.
        int lower = Math.min(a, b);
        int upper = Math.max(a, b);
        return Math.max(lower, Math.min(c, upper));
    }
}

// Time Complexity: O(1)
// Space Complexity: O(1)

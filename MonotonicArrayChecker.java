public class MonotonicArrayChecker {

    public boolean isMonotonic(int[] nums) {
        boolean increasing = true;
        boolean decreasing = true;
        for (int i = 1; i < nums.length; i++) {
            increasing &= nums[i - 1] <= nums[i];
            decreasing &= nums[i - 1] >= nums[i];
            if (!increasing && !decreasing) {
                return false;
            }
        }
        return true;
    }
}

// Time Complexity: O(n)
// Space Complexity: O(1)

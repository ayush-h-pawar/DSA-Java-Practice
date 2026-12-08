public class SubarraysWithBoundedMaximum {

    public int numSubarrayBoundedMax(int[] nums, int left, int right) {
        int lastTooLarge = -1;
        int lastInRange = -1;
        int total = 0;

        for (int end = 0; end < nums.length; end++) {
            if (nums[end] > right) {
                lastTooLarge = end;
            } else if (nums[end] >= left) {
                lastInRange = end;
            }
            // Valid starts follow the last oversized value and include an in-range value.
            total += Math.max(0, lastInRange - lastTooLarge);
        }
        return total;
    }
}

// Time Complexity: O(n)
// Space Complexity: O(1)

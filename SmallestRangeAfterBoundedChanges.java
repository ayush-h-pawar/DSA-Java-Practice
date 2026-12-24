public class SmallestRangeAfterBoundedChanges {

    // The input is nonempty and the result fits in an int.
    public int smallestRangeI(int[] nums, int k) {
        int minimum = nums[0];
        int maximum = nums[0];
        for (int value : nums) {
            minimum = Math.min(minimum, value);
            maximum = Math.max(maximum, value);
        }
        // Each end of the range can move inward by at most k.
        return (int) Math.max(0L, (long) maximum - minimum - 2L * k);
    }
}

// Time Complexity: O(n)
// Space Complexity: O(1)

public class PartitionArrayDisjointIntervals {

    // The input guarantees a partition into two nonempty intervals.
    public int partitionDisjoint(int[] nums) {
        int leftEnd = 0;
        int leftMax = nums[0];
        int seenMax = nums[0];

        for (int i = 1; i < nums.length; i++) {
            seenMax = Math.max(seenMax, nums[i]);
            if (nums[i] < leftMax) {
                // This value cannot stay on the right, so the entire gap joins the left.
                leftEnd = i;
                leftMax = seenMax;
            }
        }
        return leftEnd + 1;
    }
}

// Time Complexity: O(n)
// Space Complexity: O(1)

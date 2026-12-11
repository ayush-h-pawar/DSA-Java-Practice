public class ArrayPivotIndex {

    public int pivotIndex(int[] nums) {
        long total = 0;
        for (int value : nums) {
            total += value;
        }

        long left = 0;
        for (int i = 0; i < nums.length; i++) {
            if (left == total - left - nums[i]) {
                return i;
            }
            left += nums[i];
        }
        return -1;
    }
}

// Time Complexity: O(n)
// Space Complexity: O(1)

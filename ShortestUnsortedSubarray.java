public class ShortestUnsortedSubarray {

    public int findUnsortedSubarray(int[] nums) {
        int right = -1;
        int largest = Integer.MIN_VALUE;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] < largest) {
                right = i;
            }
            largest = Math.max(largest, nums[i]);
        }
        if (right == -1) {
            return 0;
        }

        int left = 0;
        int smallest = Integer.MAX_VALUE;
        for (int i = nums.length - 1; i >= 0; i--) {
            if (nums[i] > smallest) {
                left = i;
            }
            smallest = Math.min(smallest, nums[i]);
        }
        return right - left + 1;
    }
}

// Time Complexity: O(n)
// Space Complexity: O(1)

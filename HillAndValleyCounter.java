public class HillAndValleyCounter {

    public int countHillValley(int[] nums) {
        int count = 0;
        int left = 0;
        for (int middle = 1; middle + 1 < nums.length; middle++) {
            int right = middle + 1;
            if (nums[middle] == nums[right]) {
                continue;
            }
            // Evaluate each plateau once, at its right edge.
            if ((nums[left] < nums[middle] && nums[middle] > nums[right])
                    || (nums[left] > nums[middle] && nums[middle] < nums[right])) {
                count++;
            }
            left = middle;
        }
        return count;
    }
}

// Time Complexity: O(n)
// Space Complexity: O(1)

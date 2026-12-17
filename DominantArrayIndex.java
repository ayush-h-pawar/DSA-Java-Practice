public class DominantArrayIndex {

    // The array is nonempty and has a unique maximum.
    public int dominantIndex(int[] nums) {
        int largest = 0;
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] > nums[largest]) {
                largest = i;
            }
        }
        for (int i = 0; i < nums.length; i++) {
            if (i != largest && nums[largest] < 2L * nums[i]) {
                return -1;
            }
        }
        return largest;
    }
}

// Time Complexity: O(n)
// Space Complexity: O(1)

public class MaximumWidthRamp {

    public int maxWidthRamp(int[] nums) {
        int[] candidates = new int[nums.length];
        int size = 0;

        // Only strict prefix minima can improve the left endpoint.
        for (int i = 0; i < nums.length; i++) {
            if (size == 0 || nums[i] < nums[candidates[size - 1]]) {
                candidates[size++] = i;
            }
        }

        int widest = 0;
        for (int right = nums.length - 1; right >= 0 && size > 0; right--) {
            // The first match from the right gives this candidate its widest ramp.
            while (size > 0 && nums[candidates[size - 1]] <= nums[right]) {
                widest = Math.max(widest, right - candidates[--size]);
            }
        }
        return widest;
    }
}

// Time Complexity: O(n)
// Space Complexity: O(n)

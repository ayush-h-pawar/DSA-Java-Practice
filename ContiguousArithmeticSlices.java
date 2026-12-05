public class ContiguousArithmeticSlices {

    public int numberOfArithmeticSlices(int[] nums) {
        int endingHere = 0;
        int total = 0;

        for (int i = 2; i < nums.length; i++) {
            long currentDifference = (long) nums[i] - nums[i - 1];
            long previousDifference = (long) nums[i - 1] - nums[i - 2];
            if (currentDifference == previousDifference) {
                // Extend every slice ending at i - 1 and add the new length-three slice.
                endingHere++;
                total += endingHere;
            } else {
                endingHere = 0;
            }
        }
        return total;
    }
}

// Time Complexity: O(n)
// Space Complexity: O(1)

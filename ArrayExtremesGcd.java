public class ArrayExtremesGcd {

    public int findGCD(int[] nums) {
        int smallest = nums[0];
        int largest = nums[0];
        for (int value : nums) {
            smallest = Math.min(smallest, value);
            largest = Math.max(largest, value);
        }

        while (smallest != 0) {
            int remainder = largest % smallest;
            largest = smallest;
            smallest = remainder;
        }
        return largest;
    }
}

// Time Complexity: O(n + log M), where M is the largest input
// Space Complexity: O(1)

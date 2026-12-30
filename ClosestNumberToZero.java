public class ClosestNumberToZero {

    public int findClosestNumber(int[] nums) {
        int closest = nums[0];
        for (int value : nums) {
            long distance = Math.abs((long) value);
            long bestDistance = Math.abs((long) closest);
            if (distance < bestDistance || (distance == bestDistance && value > closest)) {
                closest = value;
            }
        }
        return closest;
    }
}

// Time Complexity: O(n)
// Space Complexity: O(1)

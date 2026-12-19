public class MaxConsecutiveOnes {

    public int findMaxConsecutiveOnes(int[] nums) {
        int consecutive = 0;
        int longest = 0;
        for (int bit : nums) {
            consecutive = bit == 1 ? consecutive + 1 : 0;
            longest = Math.max(longest, consecutive);
        }
        return longest;
    }
}

// Time Complexity: O(n)
// Space Complexity: O(1)

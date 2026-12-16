import java.util.Arrays;

public class BalancedBinarySubarray {

    public int findMaxLength(int[] nums) {
        int offset = nums.length;
        int[] first = new int[2 * offset + 1];
        Arrays.fill(first, -2);
        first[offset] = -1;

        int balance = offset;
        int longest = 0;
        for (int i = 0; i < nums.length; i++) {
            balance += nums[i] == 0 ? -1 : 1;
            if (first[balance] == -2) {
                first[balance] = i;
            } else {
                // Equal prefix balances enclose equally many zeros and ones.
                longest = Math.max(longest, i - first[balance]);
            }
        }
        return longest;
    }
}

// Time Complexity: O(n)
// Space Complexity: O(n)

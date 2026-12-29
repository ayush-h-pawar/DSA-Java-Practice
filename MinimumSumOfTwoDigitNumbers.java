public class MinimumSumOfTwoDigitNumbers {

    public int minimumSum(int num) {
        int[] digits = new int[4];
        for (int i = 0; i < digits.length; i++) {
            digits[i] = num % 10;
            num /= 10;
        }
        java.util.Arrays.sort(digits);

        // Put the two smallest digits in the tens positions.
        return 10 * (digits[0] + digits[1]) + digits[2] + digits[3];
    }
}

// Time Complexity: O(1)
// Space Complexity: O(1)

public class EvenDigitNumberCount {

    public int findNumbers(int[] nums) {
        int evenCount = 0;
        for (int value : nums) {
            long magnitude = Math.abs((long) value);
            int digits = 1;
            while (magnitude >= 10) {
                magnitude /= 10;
                digits++;
            }
            if (digits % 2 == 0) {
                evenCount++;
            }
        }
        return evenCount;
    }
}

// Time Complexity: O(n) for fixed-width integers
// Space Complexity: O(1)

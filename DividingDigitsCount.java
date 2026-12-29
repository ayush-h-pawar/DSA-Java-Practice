public class DividingDigitsCount {

    public int countDigits(int num) {
        int count = 0;
        for (int remaining = num; remaining > 0; remaining /= 10) {
            int digit = remaining % 10;
            if (digit != 0 && num % digit == 0) {
                count++;
            }
        }
        return count;
    }
}

// Time Complexity: O(log(num + 1))
// Space Complexity: O(1)

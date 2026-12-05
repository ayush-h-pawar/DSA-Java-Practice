public class ConsecutivePositiveSumCount {

    public int consecutiveNumbersSum(int n) {
        int ways = 0;
        long remaining = n;

        // Subtract 0 + 1 + ... + (length - 1) to recover length copies of the start.
        for (long length = 1; remaining >= length; length++) {
            if (remaining % length == 0) {
                ways++;
            }
            remaining -= length;
        }
        return ways;
    }
}

// Time Complexity: O(sqrt(n))
// Space Complexity: O(1)

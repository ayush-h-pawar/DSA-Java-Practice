public class TribonacciNumber {

    // The result fits in an int for 0 <= n <= 37.
    public int tribonacci(int n) {
        if (n < 3) {
            return n == 0 ? 0 : 1;
        }

        int oldest = 0;
        int previous = 1;
        int current = 1;
        for (int index = 3; index <= n; index++) {
            int next = oldest + previous + current;
            oldest = previous;
            previous = current;
            current = next;
        }
        return current;
    }
}

// Time Complexity: O(n)
// Space Complexity: O(1)

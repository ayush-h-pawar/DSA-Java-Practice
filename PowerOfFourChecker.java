public class PowerOfFourChecker {

    public boolean isPowerOfFour(int n) {
        // A power of four has one set bit at an even zero-based position.
        return n > 0 && (n & (n - 1)) == 0 && (n & 0x55555555) != 0;
    }
}

// Time Complexity: O(1)
// Space Complexity: O(1)

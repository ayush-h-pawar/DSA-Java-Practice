public class CircularGameWinner {

    // Both n and k are positive.
    public int findTheWinner(int n, int k) {
        long winner = 0;
        for (long size = 2; size <= n; size++) {
            // Offset the smaller circle's winner by the k positions counted.
            winner = (winner + k) % size;
        }
        return (int) winner + 1;
    }
}

// Time Complexity: O(n)
// Space Complexity: O(1)

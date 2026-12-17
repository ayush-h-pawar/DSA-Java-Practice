public class HammingDistance {

    public int hammingDistance(int x, int y) {
        int differing = x ^ y;
        int distance = 0;
        while (differing != 0) {
            differing &= differing - 1;
            distance++;
        }
        return distance;
    }
}

// Time Complexity: O(1)
// Space Complexity: O(1)

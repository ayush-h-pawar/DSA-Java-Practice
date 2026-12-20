public class HighestAltitude {

    public int largestAltitude(int[] gain) {
        int altitude = 0;
        int highest = 0;
        for (int change : gain) {
            altitude += change;
            highest = Math.max(highest, altitude);
        }
        return highest;
    }
}

// Time Complexity: O(n)
// Space Complexity: O(1)

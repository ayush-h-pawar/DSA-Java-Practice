public class MaxDistanceToClosestSeat {

    // At least one seat is occupied.
    public int maxDistToClosest(int[] seats) {
        int previous = -1;
        int best = 0;

        for (int i = 0; i < seats.length; i++) {
            if (seats[i] == 1) {
                // A seat in the middle of an interior gap is farthest from either end.
                int distance = previous == -1 ? i : (i - previous) / 2;
                best = Math.max(best, distance);
                previous = i;
            }
        }
        return Math.max(best, seats.length - 1 - previous);
    }
}

// Time Complexity: O(n)
// Space Complexity: O(1)

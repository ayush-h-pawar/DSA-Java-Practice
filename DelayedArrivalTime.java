public class DelayedArrivalTime {

    public int findDelayedArrivalTime(int arrivalTime, int delayedTime) {
        return (int) (((long) arrivalTime + delayedTime) % 24);
    }
}

// Time Complexity: O(1)
// Space Complexity: O(1)

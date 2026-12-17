public class WaterBottleExchange {

    // At least two empty bottles are required per exchange.
    public int numWaterBottles(int numBottles, int numExchange) {
        // Each exchange reduces the empty-bottle count by numExchange - 1.
        // The final exchange still needs one extra empty bottle upfront.
        if (numBottles == 0) {
            return 0;
        }
        return numBottles + (numBottles - 1) / (numExchange - 1);
    }
}

// Time Complexity: O(1)
// Space Complexity: O(1)

public class GrumpyBookstoreCustomers {

    public int maxSatisfied(int[] customers, int[] grumpy, int minutes) {
        int satisfied = 0;
        int windowGain = 0;
        int bestGain = 0;

        for (int i = 0; i < customers.length; i++) {
            if (grumpy[i] == 0) {
                satisfied += customers[i];
            } else {
                windowGain += customers[i];
            }

            int outgoing = i - minutes;
            if (outgoing >= 0 && grumpy[outgoing] == 1) {
                windowGain -= customers[outgoing];
            }
            bestGain = Math.max(bestGain, windowGain);
        }

        return satisfied + bestGain;
    }
}

// Time Complexity: O(n)
// Space Complexity: O(1)

public class TicketBuyingTime {

    public int timeRequiredToBuy(int[] tickets, int k) {
        int targetTurns = tickets[k];
        int seconds = 0;
        for (int i = 0; i < tickets.length; i++) {
            // People behind k miss k's final round.
            int availableTurns = i <= k ? targetTurns : targetTurns - 1;
            seconds += Math.min(tickets[i], availableTurns);
        }
        return seconds;
    }
}

// Time Complexity: O(n)
// Space Complexity: O(1)

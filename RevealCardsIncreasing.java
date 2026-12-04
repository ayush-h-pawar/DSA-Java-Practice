import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

public class RevealCardsIncreasing {

    public int[] deckRevealedIncreasing(int[] deck) {
        int[] sorted = deck.clone();
        Arrays.sort(sorted);
        int[] result = new int[deck.length];
        Deque<Integer> positions = new ArrayDeque<>();

        for (int i = 0; i < deck.length; i++) {
            positions.addLast(i);
        }

        // Assign each ascending card to the next position revealed by the process.
        for (int card : sorted) {
            result[positions.removeFirst()] = card;
            if (!positions.isEmpty()) {
                positions.addLast(positions.removeFirst());
            }
        }
        return result;
    }
}

// Time Complexity: O(n log n)
// Space Complexity: O(n)

import java.util.HashMap;
import java.util.Map;

public class RabbitsInForest {

    public int numRabbits(int[] answers) {
        Map<Integer, Integer> remaining = new HashMap<>();
        int total = 0;

        for (int answer : answers) {
            int available = remaining.getOrDefault(answer, 0);
            if (available == 0) {
                // Start a new color group and count its unreported members too.
                total += answer + 1;
                remaining.put(answer, answer);
            } else {
                remaining.put(answer, available - 1);
            }
        }
        return total;
    }
}

// Time Complexity: O(n) expected
// Space Complexity: O(d), where d is the number of distinct answers

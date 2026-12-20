import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

public class UniqueNumberOfOccurrences {

    public boolean uniqueOccurrences(int[] arr) {
        Map<Integer, Integer> counts = new HashMap<>();
        for (int value : arr) {
            counts.merge(value, 1, Integer::sum);
        }
        return new HashSet<>(counts.values()).size() == counts.size();
    }
}

// Time Complexity: O(n) expected
// Space Complexity: O(n)

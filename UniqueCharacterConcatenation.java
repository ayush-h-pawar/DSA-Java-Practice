import java.util.ArrayList;
import java.util.List;

public class UniqueCharacterConcatenation {

    // Input words contain only lowercase English letters.
    public int maxLength(List<String> words) {
        List<Integer> combinations = new ArrayList<>();
        combinations.add(0);
        int best = 0;

        for (String word : words) {
            int mask = 0;
            for (int i = 0; i < word.length(); i++) {
                mask |= 1 << (word.charAt(i) - 'a');
            }
            if (mask == 0 || Integer.bitCount(mask) != word.length()) {
                continue;
            }

            // Extend only combinations built before this word was considered.
            int existing = combinations.size();
            for (int i = 0; i < existing; i++) {
                int used = combinations.get(i);
                if ((used & mask) == 0) {
                    int combined = used | mask;
                    combinations.add(combined);
                    best = Math.max(best, Integer.bitCount(combined));
                }
            }
        }
        return best;
    }
}

// Time Complexity: O(total word length + 2^n)
// Space Complexity: O(2^n)

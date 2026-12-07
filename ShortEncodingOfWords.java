import java.util.HashSet;
import java.util.Set;

public class ShortEncodingOfWords {

    public int minimumLengthEncoding(String[] words) {
        Set<String> required = new HashSet<>();
        for (String word : words) {
            required.add(word);
        }

        // A proper suffix can share the longer word's terminating separator.
        for (String word : words) {
            for (int start = 1; start < word.length(); start++) {
                required.remove(word.substring(start));
            }
        }

        int length = 0;
        for (String word : required) {
            length += word.length() + 1;
        }
        return length;
    }
}

// Time Complexity: O(n * m^2) expected, where m is the maximum word length
// Space Complexity: O(n + m) auxiliary, excluding input strings

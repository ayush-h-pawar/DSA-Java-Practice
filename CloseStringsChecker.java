import java.util.Arrays;

public class CloseStringsChecker {

    // Both words contain only lowercase English letters.
    public boolean closeStrings(String word1, String word2) {
        if (word1.length() != word2.length()) {
            return false;
        }

        int[] first = new int[26];
        int[] second = new int[26];
        for (int i = 0; i < word1.length(); i++) {
            first[word1.charAt(i) - 'a']++;
            second[word2.charAt(i) - 'a']++;
        }

        // Frequency swaps preserve the set of letters present in the word.
        for (int i = 0; i < first.length; i++) {
            if ((first[i] == 0) != (second[i] == 0)) {
                return false;
            }
        }

        Arrays.sort(first);
        Arrays.sort(second);
        return Arrays.equals(first, second);
    }
}

// Time Complexity: O(n) for a fixed alphabet
// Space Complexity: O(1)

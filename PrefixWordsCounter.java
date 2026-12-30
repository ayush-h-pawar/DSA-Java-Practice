public class PrefixWordsCounter {

    public int countPrefixes(String[] words, String s) {
        int count = 0;
        for (String word : words) {
            if (s.startsWith(word)) {
                count++;
            }
        }
        return count;
    }
}

// Time Complexity: O(n + c), where c is the total length of the candidate words
// Space Complexity: O(1)

public class RedistributeCharacters {

    // Words contain lowercase English letters.
    public boolean makeEqual(String[] words) {
        if (words.length == 0) {
            return true;
        }

        int[] counts = new int[26];
        for (String word : words) {
            for (int i = 0; i < word.length(); i++) {
                counts[word.charAt(i) - 'a']++;
            }
        }

        for (int count : counts) {
            if (count % words.length != 0) {
                return false;
            }
        }
        return true;
    }
}

// Time Complexity: O(n + c), where c is the total number of characters
// Space Complexity: O(1)

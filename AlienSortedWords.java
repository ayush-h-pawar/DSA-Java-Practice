public class AlienSortedWords {

    public boolean isAlienSorted(String[] words, String order) {
        int[] ranks = new int[26];
        for (int i = 0; i < order.length(); i++) {
            ranks[order.charAt(i) - 'a'] = i;
        }

        for (int i = 1; i < words.length; i++) {
            if (!inOrder(words[i - 1], words[i], ranks)) {
                return false;
            }
        }
        return true;
    }

    private boolean inOrder(String left, String right, int[] ranks) {
        int sharedLength = Math.min(left.length(), right.length());
        for (int i = 0; i < sharedLength; i++) {
            char a = left.charAt(i);
            char b = right.charAt(i);
            if (a != b) {
                return ranks[a - 'a'] < ranks[b - 'a'];
            }
        }
        return left.length() <= right.length();
    }
}

// Time Complexity: O(n + c), where c is the total character count of n words
// Space Complexity: O(1)

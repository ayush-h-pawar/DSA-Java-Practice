public class TruncateSentence {

    public String truncateSentence(String s, int k) {
        // Words are separated by single spaces, and k is positive.
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == ' ' && --k == 0) {
                return s.substring(0, i);
            }
        }
        return s;
    }
}

// Time Complexity: O(n)
// Space Complexity: O(1) auxiliary, excluding output

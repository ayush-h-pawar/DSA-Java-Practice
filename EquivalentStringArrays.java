public class EquivalentStringArrays {

    public boolean arrayStringsAreEqual(String[] word1, String[] word2) {
        int leftWord = 0;
        int rightWord = 0;
        int leftChar = 0;
        int rightChar = 0;

        while (true) {
            // Move past exhausted fragments before comparing the next characters.
            while (leftWord < word1.length && leftChar == word1[leftWord].length()) {
                leftWord++;
                leftChar = 0;
            }
            while (rightWord < word2.length && rightChar == word2[rightWord].length()) {
                rightWord++;
                rightChar = 0;
            }
            if (leftWord == word1.length || rightWord == word2.length) {
                return leftWord == word1.length && rightWord == word2.length;
            }
            if (word1[leftWord].charAt(leftChar++) != word2[rightWord].charAt(rightChar++)) {
                return false;
            }
        }
    }
}

// Time Complexity: O(n + c), where n is the number of fragments and c is the total character count
// Space Complexity: O(1)

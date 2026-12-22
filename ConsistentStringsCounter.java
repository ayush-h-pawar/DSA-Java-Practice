public class ConsistentStringsCounter {

    public int countConsistentStrings(String allowed, String[] words) {
        int allowedLetters = 0;
        for (int i = 0; i < allowed.length(); i++) {
            allowedLetters |= 1 << (allowed.charAt(i) - 'a');
        }

        int consistent = 0;
        for (String word : words) {
            int index = 0;
            while (index < word.length()) {
                int letter = 1 << (word.charAt(index) - 'a');
                if ((allowedLetters & letter) == 0) {
                    break;
                }
                index++;
            }
            if (index == word.length()) {
                consistent++;
            }
        }
        return consistent;
    }
}

// Time Complexity: O(a + n + c), where a is the allowed length, n is the word count, and c is the total word length
// Space Complexity: O(1)

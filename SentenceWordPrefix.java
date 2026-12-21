public class SentenceWordPrefix {

    public int isPrefixOfWord(String sentence, String searchWord) {
        int word = 1;
        int start = 0;
        for (int end = 0; end <= sentence.length(); end++) {
            if (end == sentence.length() || sentence.charAt(end) == ' ') {
                if (end - start >= searchWord.length() && sentence.startsWith(searchWord, start)) {
                    return word;
                }
                start = end + 1;
                word++;
            }
        }
        return -1;
    }
}

// Time Complexity: O(n)
// Space Complexity: O(1)
